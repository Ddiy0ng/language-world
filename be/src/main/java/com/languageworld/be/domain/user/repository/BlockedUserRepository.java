package com.languageworld.be.domain.user.repository;

import org.springframework.data.repository.query.Param;
import com.languageworld.be.domain.user.entity.BlockedUser;
import com.languageworld.be.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface BlockedUserRepository extends JpaRepository<BlockedUser, Long> {

    @Query(
            """
                SELECT CASE WHEN COUNT(blockedUser) > 0 THEN true ELSE false END
                FROM BlockedUser blockedUser
                WHERE (
                    blockedUser.user.uuid = :userUuid AND blockedUser.blockedUser.uuid = :blockUuid
                )
            """
    )
    boolean existsByUser_UuidAndBlockedUser_Uuid(UUID userUuid, UUID blockUuid);

    List<BlockedUser> findAllByUser_Uuid(UUID uuid);

    // 내가 차단했거나 나를 차단한 관계 전부
    @Query(
            """
                SELECT blockedUser
                FROM BlockedUser blockedUser
                WHERE blockedUser.user.uuid = :uuid
                    OR blockedUser.blockedUser.uuid = :uuid
            """
    )
    List<BlockedUser> findAllBlockedEachOther(@Param("uuid") UUID uuid);

    void deleteAllByUserOrBlockedUser(User user, User blockedUser);
}
