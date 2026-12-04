package com.languageworld.be.domain.chat.service;

import com.languageworld.be.domain.chat.dto.response.*;
import com.languageworld.be.domain.chat.entity.Chat;
import com.languageworld.be.domain.chat.entity.Chatroom;
import com.languageworld.be.domain.chat.entity.ChatroomUser;
import com.languageworld.be.domain.chat.enumGroup.ChatroomTypeCode;
import com.languageworld.be.domain.chat.repository.ChatRepository;
import com.languageworld.be.domain.chat.repository.ChatroomRepository;
import com.languageworld.be.domain.chat.repository.ChatroomUserRepository;
import com.languageworld.be.domain.user.dto.response.UserSummaryResponseDto;
import com.languageworld.be.domain.user.entity.User;
import com.languageworld.be.domain.user.service.BlockedUserUtil;
import com.languageworld.be.domain.user.service.FriendUtil;
import com.languageworld.be.domain.user.service.UserUtil;
import com.languageworld.be.global.auth.entity.CustomPrincipal;
import com.languageworld.be.global.exception.CustomException;
import com.languageworld.be.global.exception.enumGroup.CustomExceptionCode;
import com.languageworld.be.global.log.CustomLogger;
import com.languageworld.be.global.log.enumGroup.LogEventCode;
import com.languageworld.be.global.log.enumGroup.LogEventReasonCode;
import com.languageworld.be.global.webSocket.dto.WebSocketEventResponseDto;
import com.languageworld.be.global.webSocket.enumGroup.WebSocketEventTypeCode;
import com.languageworld.be.global.webSocket.enumGroup.WebSocketPurposeCode;
import com.languageworld.be.global.webSocket.service.WebSocketService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;
    private final ChatroomRepository chatroomRepository;
    private final ChatroomUserRepository chatroomUserRepository;
    private final UserUtil userUtil;
    private final ChatroomUserUtil chatroomUserUtil;
    private final ChatroomUtil chatroomUtil;
    private final FriendUtil friendUtil;
    private final BlockedUserUtil blockedUserUtil;
    private final WebSocketService webSocketService;

    // 친구창 통해 채팅방 입장(dm)
    @Transactional
    public FriendChatroomEnterResponseDto enterFriendChatroom(CustomPrincipal customPrincipal, UUID userUuid) {

        UUID authenticatedUserUuid = customPrincipal.uuid();

        // 자기 자신과 채팅 불가
        if(authenticatedUserUuid.equals(userUuid)) {

            CustomLogger.warn(
                    LogEventCode.CHAT,
                    "FAIL",
                    LogEventReasonCode.CANT_CHAT_WITH_SELF,
                    LogEventReasonCode.CANT_CHAT_WITH_SELF.getMessage(),
                    authenticatedUserUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.CANT_CHAT_WITH_SELF);
        }

        // 상대 탈퇴 여부
        userUtil.deletedUserCheckByUserUuid(userUuid);

        // 수락된 친구인지
        friendUtil.acceptedFriendCheck(authenticatedUserUuid, userUuid);

        // 양방향 차단 여부
        blockedUserUtil.blockedEachOtherCheck(authenticatedUserUuid, userUuid);

        // 두 사람의 개인방 조회(퇴장 여부 무관)
        String personalKey = Chatroom.createPersonalKey(authenticatedUserUuid, userUuid);
        Optional<Chatroom> optionalChatroom = chatroomRepository.findByPersonalKey(personalKey);

        if(optionalChatroom.isPresent()) {

            Chatroom chatroom = optionalChatroom.get();

            // 본인 이전 퇴장 여부 확인, 재입장(quitAt을 null로)
            ChatroomUser chatroomUser = chatroomUserUtil.getChatroomUserByChatroomIdAndUserUuid(chatroom.getId(), authenticatedUserUuid);
            if(chatroomUser.getQuitAt() != null) {
                chatroomUser.reEnterChatroom();

                WebSocketChatroomMemberResponseDto webSocketChatroomMemberResponseDto = WebSocketChatroomMemberResponseDto.of(chatroom, chatroomUser.getUser());
                WebSocketEventResponseDto<WebSocketChatroomMemberResponseDto> webSocketEventResponseDto = WebSocketEventResponseDto.from(WebSocketEventTypeCode.JOINED, webSocketChatroomMemberResponseDto);
                webSocketService.sendToRoom(WebSocketPurposeCode.CHAT, chatroom.getId(), webSocketEventResponseDto);
            }

            return FriendChatroomEnterResponseDto.from(chatroom.getId());
        }

        User authenticatedUser = userUtil.getUserByUuid(authenticatedUserUuid);
        User friend = userUtil.getUserByUuid(userUuid);

        // 동시 요청이면 여기서 personal_key unique 위반 발생
        Chatroom chatroom = Chatroom.ofPersonal(authenticatedUser, friend);
        chatroomRepository.save(chatroom);

        chatroomUserRepository.save(ChatroomUser.of(authenticatedUser, chatroom));
        chatroomUserRepository.save(ChatroomUser.of(friend, chatroom));

        return FriendChatroomEnterResponseDto.from(chatroom.getId());
    }

    @Transactional
    public ChatCursorResponseDto findChatList(CustomPrincipal customPrincipal, Long chatroomId, Long cursor) {

        UUID userUuid = customPrincipal.uuid();

        // 채팅방 멤버 여부 확인
        chatroomUserUtil.getChatroomUserByChatroomIdAndUserUuid(chatroomId, userUuid);

        // 채팅방 에시지 히스토리 조회
        Slice<Chat> chatSlice = findChat(chatroomId, userUuid, cursor);

        List<ChatResponseDto> chatResponseDtoList = chatSlice.getContent().stream()
                .map(chat -> ChatResponseDto.from(chat, UserSummaryResponseDto.from(chat.getSender()), chat.getChatroom().getId()))
                .toList();

        boolean hasNext = chatSlice.hasNext();

        Long nextCursor = null;
        // 다음 있을 때 커서 등록
        if(hasNext && !chatSlice.isEmpty()) {

            // 마지막 요소의 인덱스를 다음 커서로
            nextCursor = chatSlice.getContent().get(chatSlice.getNumberOfElements() - 1).getId();
        }

        return ChatCursorResponseDto.from(nextCursor, hasNext, chatResponseDtoList);
    }

    @Transactional
    public ChatroomCursorResponseDto findChatroomList(CustomPrincipal customPrincipal, String keyword, Long cursor) {

        UUID userUuid = customPrincipal.uuid();

        Slice<Chatroom> chatroomSlice = findChatroom(userUuid, keyword, cursor);
        List<ChatroomResponseDto> chatroomResponseDtoList = chatroomSlice.getContent().stream()
                .map(chatroom ->
                        ChatroomResponseDto.from(
                                chatroom,
                                chatroom.getChatroomType() == ChatroomTypeCode.PERSONAL
                                        ? chatroomUserUtil.getPersonalChatroomOpposite(chatroom.getId(), userUuid).getUser()
                                        : null,
                                findLastChat(chatroom.getId(), userUuid)
                        ))
                .toList();

        boolean hasNext = chatroomSlice.hasNext();

        Long nextCursor = null;
        // 다음 있을 때 커서 등록
        if(hasNext && !chatroomSlice.isEmpty()) {

            // 마지막 요소의 인덱스를 다음 커서로
            nextCursor = chatroomSlice.getContent().get(chatroomSlice.getNumberOfElements() - 1).getId();
        }

        return ChatroomCursorResponseDto.from(nextCursor, hasNext, chatroomResponseDtoList);
    }

    @Transactional
    public void quitChatroom(CustomPrincipal customPrincipal, Long chatroomId) {

        UUID userUuid = customPrincipal.uuid();

        // 멤버
        ChatroomUser chatroomUser = chatroomUserUtil.getChatroomUserByChatroomIdAndUserUuid(chatroomId, userUuid);

        // 채팅방 조회
        Chatroom chatroom = chatroomUtil.getChatroomById(chatroomId, userUuid);

        // 이미 퇴장했는지 확인
        if(chatroomUser.getQuitAt() != null) {

            CustomLogger.warn(LogEventCode.CHAT,
                    "FAIL",
                    LogEventReasonCode.QUIT_CHATROOM_USER,
                    LogEventReasonCode.QUIT_CHATROOM_USER.getMessage()
                            + " - chatroomId: " + chatroomId
                            + " - chatroomUserId: " + chatroomUser.getId(),
                    userUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.QUIT_CHATROOM_USER);
        }

        quit(chatroom, chatroomUser);
    }

    // 회원 탈퇴: 참여 중인 채팅방 모두 나가기(나가기와 같은 규칙)
    @Transactional
    public void quitAllChatroom(UUID userUuid) {

        List<ChatroomUser> chatroomUserList = chatroomUserRepository.findAllByUser_UuidAndQuitAtIsNull(userUuid);

        for (ChatroomUser chatroomUser : chatroomUserList)
            quit(chatroomUser.getChatroom(), chatroomUser);
    }

    // 나가기 처리: 마지막 사람이면 방 삭제, 아니면 quitAt 기록·방장 계승·퇴장 알림
    private void quit(Chatroom chatroom, ChatroomUser chatroomUser) {

        UUID userUuid = chatroomUser.getUser().getUuid();

        // 본인을 뺀, 아직 나가지 않은 인원
        long remainingSize = chatroom.getChatroomUserList().stream()
                .filter(member -> member.getQuitAt() == null)
                .filter(member -> !member.getUser().getUuid().equals(userUuid))
                .count();

        // 마지막 사람: 채팅방 삭제(채팅 내역·멤버도 cascade로 삭제), 알릴 사람 없음
        if(remainingSize == 0) {
            chatroomRepository.delete(chatroom);
            return;
        }

        // quitAt 기록
        chatroomUser.quitChatroom();

        // 방장이면 방장 계승
        if(chatroom.getHost().getUuid().equals(userUuid)) {

            ChatroomUser newHost = chatroomUserUtil.getOldestChatroomUser(chatroom.getId(), userUuid);
            chatroom.changeHost(newHost.getUser());
        }

        // 남은 사람들에게 퇴장 알림
        WebSocketChatroomMemberResponseDto webSocketChatroomMemberResponseDto = WebSocketChatroomMemberResponseDto.of(chatroom, chatroomUser.getUser());
        WebSocketEventResponseDto<WebSocketChatroomMemberResponseDto> webSocketEventResponseDto = WebSocketEventResponseDto.from(WebSocketEventTypeCode.LEFT, webSocketChatroomMemberResponseDto);
        webSocketService.sendToRoom(WebSocketPurposeCode.CHAT, chatroom.getId(), webSocketEventResponseDto);
    }

    private Chat findLastChat(Long chatroomId, UUID userUuid) {

        Slice<Chat> chatSlice = chatRepository.findSlice(chatroomId, userUuid, PageRequest.of(0, 1), null);
        return chatSlice.isEmpty() ? null : chatSlice.getContent().get(0);
    }

    private Slice<Chat> findChat(Long chatroomId, UUID userUuid, Long cursor) {

        int size = 30;
        Pageable pageable = PageRequest.of(0, size);

        return chatRepository.findSlice(chatroomId, userUuid, pageable, cursor);
    }

    private Slice<Chatroom> findChatroom(UUID  userUuid, String keyword, Long cursor) {

        int size = 20;
        Pageable pageable = PageRequest.of(0, size);

        return chatroomRepository.findSlice(userUuid, keyword, pageable, cursor);
    }
}
