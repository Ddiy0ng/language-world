package com.languageworld.be.domain.game.dto.response;

import com.languageworld.be.domain.game.entity.GameroomQuiz;
import lombok.Builder;

@Builder
public record GameMatchQuizResponseDto(

        int round,
        Long vocabMeaningId,
        String answer
) {

    public static GameMatchQuizResponseDto from(GameroomQuiz gameroomQuiz) {

        return GameMatchQuizResponseDto.builder()
                .round(gameroomQuiz.getRoundNumber())
                .vocabMeaningId(gameroomQuiz.getVocabMeaning().getId())
                .answer(gameroomQuiz.getVocabMeaning().getMeaning())
                .build();
    }
}