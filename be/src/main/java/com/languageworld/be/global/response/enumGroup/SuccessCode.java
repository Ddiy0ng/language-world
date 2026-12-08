package com.languageworld.be.global.response.enumGroup;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Getter
public enum SuccessCode {

    // AUTH
    SIGNUP_SUCCESS(
            HttpStatus.CREATED,
            "AUTH_201",
            "회원가입에 성공했습니다."),
    LOGIN_SUCCESS(
            HttpStatus.OK,
            "AUTH_200",
            "로그인에 성공했습니다."),
    TOKEN_REISSUE_SUCCESS(
            HttpStatus.CREATED,
            "AUTH_201",
            "토큰 재발급에 성공했습니다."),
    LOGOUT_SUCCESS(
            HttpStatus.OK,
            "AUTH_200",
            "로그아웃에 성공했습니다."),
    USER_REMOVE_SUCCESS(
            HttpStatus.OK,
            "AUTH_200",
            "인증된 사용자 탈퇴에 성공했습니다."),

    // MULTIPART_FILE
    FILE_UPLOAD_SUCCESS(
            HttpStatus.OK,
            "MULTIPART_FILE_200",
            "파일 업로드를 성공했습니다."),

    // TERM
    TERM_CREATED(HttpStatus.CREATED,
            "TERM_201",
            "약관 등록을 완료했습니다."),
    TERM_AGREE_SUCCESS(HttpStatus.OK,
            "TERM_200",
            "약관 동의에 성공했습니다."),
    ALL_TERM_FIND_SUCCESS(HttpStatus.OK,
            "TERM_200",
            "약관 전체 조회에 성공했습니다."),
    ALL_ACTIVE_TERM_FIND_SUCCESS(
            HttpStatus.OK,
            "TERM_200",
            "활성화된 약관 전체 조회에 성공했습니다."),
    NOT_AGREED_ACTIVE_TERM_FIND_SUCCESS(
            HttpStatus.OK,
            "TERM_200",
            "동의하지 않은 활성화 약관 조회에 성공했습니다."),
    AGREED_TERM_FIND_SUCCESS(
            HttpStatus.OK,
            "TERM_200",
            "동의한 약관 조회에 성공했습니다."),
    TERM_STATUS_UPDATE_SUCCESS(
            HttpStatus.OK,
            "TERM_200",
            "약관 활성화에 성공했습니다."),
    AGREED_TERM_DISAGREE_SUCCESS(
            HttpStatus.OK,
            "TERM_200",
            "약관 동의 철회에 성공했습니다."),

    // USER
    AUTHENTICATED_USER_INFO_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "인증된 사용자 정보 조회에 성공했습니다."),
    USER_INFO_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "사용자의 정보 조회에 성공했습니다."),
    USER_INFO_SUMMARY_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "사용자 정보 요약 조회에 성공했습니다."),
    AUTHENTICATED_USER_INFO_CHANGE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "인증된 사용자 정보 수정에 성공했습니다."),
    AUTHENTICATED_USER_LANGUAGE_INFO_CHANGE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "인증된 사용자 언어 정보 수정에 성공했습니다."),
    AUTHENTICATED_USER_PASSWORD_CHANGE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "인증된 사용자 비밀번호 수정에 성공했습니다."),
    AUTHENTICATED_USER_PROFILE_CHANGE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "인증된 사용자  프로필 수정에 성공했습니다."),

    // Language
    ALL_LANGUAGE_AND_LEVEL_FIND_SUCCESS(
            HttpStatus.OK,
            "LANGUAGE_200",
            "지원하는 언어와 레벨 전체 조회에 성공했습니다."),

    // User
    SERVICE_ACCOUNT_REMOVE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "서비스 계정 삭제에 성공했습니다."
    ),
    SOCIAL_ACCOUNT_REMOVE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "소셜 계정 삭제에 성공했습니다."
    ),

    // FRIEND
    FRIEND_ADD_SUCCESS(
            HttpStatus.CREATED,
            "USER_200",
            "친구 요청에 성공했습니다."),
    ALL_FRIEND_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "친구 조회에 성공했습니다."),
    FRIEND_REQUEST_ACCEPT_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "친구 요청 수락에 성공했습니다."),
    FRIEND_REQUEST_REJECT_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "친구 요청 거절에 성공했습니다."),
    FRIEND_REQUEST_CANCEL_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "친구 요청 취소에 성공했습니다."),
    FRIEND_REMOVE_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "친구 삭제에 성공했습니다."),
    SENT_FRIEND_REQUEST_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "전송한 친구 요청 조회에 성공했습니다."),
    RECEIVED_FRIEND_REQUEST_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "요청받은 친구 요청 조회에 성공했습니다."),

    // BLOCKED_USER
    USER_BLOCK_SUCCESS(
            HttpStatus.CREATED,
            "USER_201",
            "사용자 차단에 성공했습니다."),
    ALL_BLOCKED_USER_FIND_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "차단한 사용자 조회에 성공했습니다."),
    BLOCK_CANCEL_SUCCESS(
            HttpStatus.OK,
            "USER_200",
            "사용자 차단 취소에 성공했습니다."),

    // POST
    POST_CREATE_SUCCESS(
            HttpStatus.CREATED,
            "POST_201",
            "게시글 저장에 성공했습니다."),
    AUTHENTICATED_USER_ALL_POST_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "인증된 사용자의 게시글 목록 조회에 성공했습니다."),
    SPECIFIC_USER_ALL_POST_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "선택한 사용자의 게시글 목록 조회에 성공했습니다."),
    POST_SEARCH_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "게시글 검색에 성공했습니다."),
    POST_DETAIL_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "게시글 상세 조회에 성공했습니다."),
    POST_CHANGE_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "게시글 수정에 성공했습니다."),
    POST_REMOVE_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "게시글 삭제에 성공했습니다."),

    // COMMENT
    COMMENT_CREATE_SUCCESS(
            HttpStatus.CREATED,
            "POST_201",
            "댓글 생성에 성공했습니다."),
    AUTHENTICATED_USER_ALL_COMMENT_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "인증된 사용자가 작성한 댓글 목록 조회에 성공했습니다."),
    SPECIFIC_USER_ALL_COMMENT_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "선택한 사용자가 작성한 댓글 목록 조회에 성공했습니다."),
    POST_ALL_COMMENT_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "해당 게시글의 댓글 목록 조회에 성공했습니다."),

    //COMMENT
    COMMENT_CHANGE_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "댓글 수정에 성공했습니다."),
    COMMENT_REMOVE_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "댓글 삭제에 성공했습니다."),

    // LIKE
    LIKE_CREATE_SUCCESS(
            HttpStatus.CREATED,
            "POST_201",
            "좋아요 추가에 성공했습니다."),
    AUTHENTICATED_USER_ALL_LIKE_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "인증된 사용자가 추가한 좋아요 목록 조회에 성공했습니다."),
    SPECIFIC_USER_ALL_LIKE_FIND_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "특정 사용자가 추가한 좋아요 목록 조회에 성공했습니다."),
    LIKE_REMOVE_SUCCESS(
            HttpStatus.OK,
            "POST_200",
            "좋아요 취소에 성공했습니다."),

    // CHAT
    CHATROOM_CREATE_SUCCESS(
            HttpStatus.CREATED,
            "CHAT_201",
            "채팅방 입장에 성공했습니다.."),
    CHAT_LIST_FIND_SUCCESS(
            HttpStatus.OK,
            "CHAT_200",
            "채팅 내역 조회에 성공했습니다.."),
    CHATROOM_LIST_FIND_SUCCESS(
            HttpStatus.OK,
            "CHAT_200",
            "채팅방 조회에 성공했습니다."),
    CHATROOM_QUIT_SUCCESS(
            HttpStatus.OK,
            "CHAT_200",
            "채팅방 퇴장에 성공했습니다."),
    CHAT_SAVE_SUCCESS(
            HttpStatus.CREATED,
            "CHAT_201",
            "채팅 저장에 성공했습니다."),
    CHAT_SEND_SUCCESS(
            HttpStatus.OK,
            "CHAT_200",
            "채팅 전송에 성공했습니다."),

    // VOCAB
    SAVED_VOCAB_SAVE_SUCCESS(
            HttpStatus.CREATED,
            "VOCAB_201",
            "개인 어휘 저장에 성공했습니다."),
    SAVED_VOCAB_SEARCH_SUCCESS(
            HttpStatus.OK,
            "VOCAB_200",
            "저장된 어휘 조회에 성공했습니다."),
    SAVED_VOCAB_MEMO_CHANGE_SUCCESS(
            HttpStatus.OK,
            "CHAT_200",
            "저장된 어휘의 메모 변경에 성공했습니다."),
    SAVED_VOCAB_DELETE_SUCCESS(
            HttpStatus.OK,
            "VOCAB_200",
            "저장된 어휘 삭제에 성공했습니다."),

    // GAME
    GAMEROOM_CREATE_SUCCESS(
            HttpStatus.CREATED,
            "GAME_201",
            "게임방 생성에 성공했습니다."),
    GAMEROOM_LIST_FIND_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임방 목록 조회에 성공했습니다."),
    GAMEROOM_ENTER_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임방 입장에 성공했습니다."),
    GAMEROOM_QUIT_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임방 퇴장에 성공했습니다."),
    GAME_START_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임 시작에 성공했습니다."),
    GAME_CHAT_SEND_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임 채팅 전송에 성공했습니다."),
    GAME_END_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임이 종료되었습니다."),
    GAME_QUIZ_FIND_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "출제 단어 조회에 성공했습니다."),
    KICK_VOTE_START_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "추방 투표를 시작했습니다."),
    KICK_VOTE_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "추방 투표에 참여했습니다."),
    GAME_KICK_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "추방 투표로 참가자를 내보냈습니다."),
    WEBSOCKET_SESSION_RENEW_SUCCESS(
            HttpStatus.OK,
            "WEBSOCKET_200",
            "실시간 연결의 인증을 갱신했습니다."),
    GAME_RESULT_LIST_FIND_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임 전적 조회에 성공했습니다."),
    GAME_MATCH_DETAIL_FIND_SUCCESS(
            HttpStatus.OK,
            "GAME_200",
            "게임 기록 상세 조회에 성공했습니다."),
    ;

    private final HttpStatus httpStatus;
    private final String customCode; //도메인명 + 상태코드
    private final String message;
}
