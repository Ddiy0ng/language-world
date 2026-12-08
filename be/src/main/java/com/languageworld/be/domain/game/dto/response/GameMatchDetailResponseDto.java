package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameResult;
import com.languageworld.be.domain.game.entity.GameroomQuiz;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
public record GameMatchDetailResponseDto(

        UUID matchUuid,
        LocalDateTime playedAt,
        String learningLanguage,
        String level,
        List<GameMatchResultResponseDto> gameMatchResultResponseDtoList,
        List<GameMatchQuizResponseDto> gameMatchQuizResponseDtoList
) {

    public static GameMatchDetailResponseDto from(UUID matchUuid, GameResult gameResult, List<GameMatchResultResponseDto> gameMatchResultResponseDtoList, List<GameMatchQuizResponseDto> gameMatchQuizResponseDtoList) {

        return GameMatchDetailResponseDto.builder()
                .matchUuid(matchUuid)
                .playedAt(gameResult.getCreatedAt())
                .learningLanguage(gameResult.getLearningLanguage().getType())
                .level(gameResult.getLevel().getLevel())
                .gameMatchResultResponseDtoList(gameMatchResultResponseDtoList)
                .gameMatchQuizResponseDtoList(gameMatchQuizResponseDtoList)
                .build();
    }
}
