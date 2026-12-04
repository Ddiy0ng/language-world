package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameState;
import com.languageworld.be.domain.game.entity.Quiz;
import lombok.Builder;

@Builder
public record WebSocketRoundEndResponseDto(

        int round,
        Long vocabMeaningId,
        String answer         // 아무도 못 맞힌 정답 공개
) {
    public static WebSocketRoundEndResponseDto from(GameState gameState) {

        Quiz quiz = gameState.currentQuiz();

        return WebSocketRoundEndResponseDto.builder()
                .round(gameState.getCurrentRound())
                .vocabMeaningId(quiz.getVocabMeaningId())
                .answer(gameState.currentQuiz().getAnswer())
                .build();
    }
}