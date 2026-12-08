package com.languageworld.be.domain.game.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record GameResultCursorResponseDto(

        Long nextCursor,
        boolean hasNext,
        List<GameResultResponseDto> gameResultResponseDtoList
) {

    public static GameResultCursorResponseDto from(Long nextCursor, boolean hasNext, List<GameResultResponseDto> gameResultResponseDtoList) {

        return GameResultCursorResponseDto.builder()
                .nextCursor(nextCursor)
                .hasNext(hasNext)
                .gameResultResponseDtoList(gameResultResponseDtoList)
                .build();
    }
}
