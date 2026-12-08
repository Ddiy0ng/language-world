package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameResult;
import com.languageworld.be.domain.user.entity.User;
import lombok.Builder;

import java.util.UUID;

@Builder
public record GameMatchResultResponseDto(

        UUID userUuid,
        String name,
        String profileImageUrl,
        int gameRank,
        int score,
        int answerSize
) {

    public static GameMatchResultResponseDto from(GameResult gameResult) {

        User participant = gameResult.getParticipant();

        return GameMatchResultResponseDto.builder()
                .userUuid(participant.getUuid())
                .name(participant.getName())
                .profileImageUrl(participant.getProfileImageUrl())
                .gameRank(gameResult.getGameRank())
                .score(gameResult.getScore())
                .answerSize(gameResult.getAnswerSize())
                .build();
    }
}
