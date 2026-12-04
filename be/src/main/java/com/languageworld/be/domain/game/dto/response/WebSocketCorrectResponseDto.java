package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameState;
import com.languageworld.be.domain.game.entity.Participant;
import com.languageworld.be.domain.game.entity.Quiz;
import lombok.Builder;

import java.util.UUID;

@Builder
public record WebSocketCorrectResponseDto(

        UUID answererUuid,
        int round,
        Long vocabMeaningId,
        String answer        // 정답 공개
) {
    public static WebSocketCorrectResponseDto of(GameState gameState, Participant answerer) {

        Quiz quiz = gameState.currentQuiz();

        return WebSocketCorrectResponseDto.builder()
                .answererUuid(answerer.getUserUuid())
                .round(gameState.getCurrentRound())
                .vocabMeaningId(quiz.getVocabMeaningId())
                .answer(gameState.currentQuiz().getAnswer())
                .build();
    }
}