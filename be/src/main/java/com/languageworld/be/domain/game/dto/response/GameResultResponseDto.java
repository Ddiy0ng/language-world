package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameResult;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record GameResultResponseDto (

        UUID matchUuid,
        LocalDateTime playedAt,
        String learningLanguage,
        String level,
        int gameRank,
        int score,
        int answerSize
) {
    
    public static GameResultResponseDto from(GameResult gameResult) {
        
        return GameResultResponseDto.builder()
                .matchUuid(gameResult.getMatchUuid())
                .playedAt(gameResult.getCreatedAt())
                .learningLanguage(gameResult.getLearningLanguage().getType())
                .level(gameResult.getLevel().getLevel())
                .gameRank(gameResult.getGameRank())
                .score(gameResult.getScore())
                .answerSize(gameResult.getAnswerSize())
                .build();
    }
}
