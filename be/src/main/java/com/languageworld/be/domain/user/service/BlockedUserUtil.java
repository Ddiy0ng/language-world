package com.languageworld.be.domain.user.service;

import java.util.Set;
import java.util.stream.Collectors;
import com.languageworld.be.domain.user.entity.BlockedUser;
import com.languageworld.be.domain.user.repository.BlockedUserRepository;
import com.languageworld.be.global.exception.enumGroup.CustomExceptionCode;
import com.languageworld.be.global.exception.CustomException;
import com.languageworld.be.global.log.CustomLogger;
import com.languageworld.be.global.log.enumGroup.LogEventCode;
import com.languageworld.be.global.log.enumGroup.LogEventReasonCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BlockedUserUtil {

    private final BlockedUserRepository blockedUserRepository;

    protected BlockedUser getBlockedUserByBlockId(UUID authenticatedUserUuid, Long blockId) {

        Optional<BlockedUser> optionalBlockedUser = blockedUserRepository.findById(blockId);

        if(optionalBlockedUser.isEmpty()) {

            CustomLogger.warn(
                    LogEventCode.USER,
                    "FAIL",
                    LogEventReasonCode.BLOCKED_USER_NOT_FOUND,
                    LogEventReasonCode.BLOCKED_USER_NOT_FOUND.getMessage()
                            + " - userUuid: " + authenticatedUserUuid
                            + " - requestId: " + blockId,
                    authenticatedUserUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.BLOCKED_USER_NOT_FOUND);
        }

        return optionalBlockedUser.get();
    }

    private void blockedUserCheck(UUID authenticatedUserUuid, UUID requestUuid) {

        if(blockedUserRepository.existsByUser_UuidAndBlockedUser_Uuid(authenticatedUserUuid, requestUuid)) {

            CustomLogger.warn(
                    LogEventCode.USER,
                    "FAIL",
                    LogEventReasonCode.REQUEST_FORBIDDEN_FOR_BLOCKED_USER,
                    LogEventReasonCode.REQUEST_FORBIDDEN_FOR_BLOCKED_USER.getMessage()
                            + " - userUuid: " + authenticatedUserUuid
                            + " - requestId: " + requestUuid,
                    authenticatedUserUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.REQUEST_FORBIDDEN_FOR_BLOCKED_USER);
        }
    }

    // 나와 차단 관계인 사용자(내가 차단 + 나를 차단)의 uuid
    public Set<UUID> getBlockedEachOtherUuidSet(UUID userUuid) {

        return blockedUserRepository.findAllBlockedEachOther(userUuid).stream()
                .map(blockedUser -> blockedUser.getUser().getUuid().equals(userUuid) ? blockedUser.getBlockedUser().getUuid() : blockedUser.getUser().getUuid())
                .collect(Collectors.toSet());
    }

    // 둘 중 누구라도 상대를 차단했으면 예외
    public void blockedEachOtherCheck(UUID authenticatedUserUuid, UUID opponentUuid) {

        // 나 -> 상대
        blockedUserCheck(authenticatedUserUuid, opponentUuid);

        // 상대 -> 나
        blockedUserCheck(opponentUuid, authenticatedUserUuid);
    }
}
