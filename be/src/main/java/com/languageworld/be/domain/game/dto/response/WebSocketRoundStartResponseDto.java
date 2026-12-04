package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameState;
import lombok.Builder;

import java.util.UUID;

@Builder
public record WebSocketRoundStartResponseDto(

        int round,
        UUID drawerUuid,      // 그리는 사람: 단어는 개인 경로 /sub/gameroomId/{id}/userUuid/{uuid}의 DRAWER_QUIZ로 받음
        int roundTime
) {
    public static WebSocketRoundStartResponseDto from(GameState gameState) {

        return WebSocketRoundStartResponseDto.builder()
                .round(gameState.getCurrentRound())
                .drawerUuid(gameState.getDrawerUuid())
                .roundTime(gameState.getRoundTime())
                .build();
    }
}