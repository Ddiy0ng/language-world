package com.languageworld.be.domain.chat.repository;

import com.languageworld.be.domain.chat.entity.ChatroomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChatroomUserRepository extends JpaRepository<ChatroomUser, Long> {

    Optional<ChatroomUser> findByChatroom_IdAndUser_Uuid(Long chatroomId, UUID userUuid);

    Optional<ChatroomUser> findFirstByChatroom_IdAndUser_UuidNotAndQuitAtIsNullOrderByEnteredAtAsc(Long chatroomId, UUID userUuid);

    Optional<ChatroomUser> findByChatroom_IdAndUser_UuidNot(Long chatroomId, UUID userUuid);

    // 아직 나가지 않은 참여 기록(회원 탈퇴 시 사용)
    List<ChatroomUser> findAllByUser_UuidAndQuitAtIsNull(UUID userUuid);
}
