package com.languageworld.be.domain.game.service;

import com.languageworld.be.domain.game.dto.response.*;
import com.languageworld.be.domain.game.entity.GameResult;
import com.languageworld.be.domain.game.entity.GameroomQuiz;
import com.languageworld.be.domain.game.repository.GameResultRepository;
import com.languageworld.be.domain.game.repository.GameroomQuizRepository;
import com.languageworld.be.global.auth.entity.CustomPrincipal;
import com.languageworld.be.global.exception.CustomException;
import com.languageworld.be.global.exception.enumGroup.CustomExceptionCode;
import com.languageworld.be.global.log.CustomLogger;
import com.languageworld.be.global.log.enumGroup.LogEventCode;
import com.languageworld.be.global.log.enumGroup.LogEventReasonCode;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GameResultService {

    private static final int GAME_RESULT_SLICE_SIZE = 10;

    private final GameResultRepository gameResultRepository;
    private final GameroomQuizRepository gameroomQuizRepository;

    @Transactional
    public GameResultCursorResponseDto findGameResultList(CustomPrincipal customPrincipal, Long cursor) {

        UUID userUuid = customPrincipal.uuid();

        Pageable pageable = PageRequest.of(0, GAME_RESULT_SLICE_SIZE);
        Slice<GameResult> gameResultSlice = gameResultRepository.findSlice(userUuid, cursor, pageable);
        List<GameResultResponseDto> gameResultResponseDtoList = gameResultSlice.getContent().stream()
                .map(GameResultResponseDto::from)
                .toList();

        boolean hasNext = gameResultSlice.hasNext();
        Long nextCursor = null;
        if(hasNext && !gameResultSlice.isEmpty())
            nextCursor = gameResultSlice.getContent().get(gameResultSlice.getNumberOfElements() - 1).getId();

        return GameResultCursorResponseDto.from(nextCursor, hasNext, gameResultResponseDtoList);
    }

    @Transactional
    public GameMatchDetailResponseDto findGameMatchDetail(CustomPrincipal customPrincipal, UUID matchUuid) {

        UUID userUuid = customPrincipal.uuid();

        // 해당 매치의 사람 별 결과 리스트
        List<GameResult> gameResultList = gameResultRepository.findAllByMatchUuidOrderByGameRankAscIdAsc(matchUuid);
        if(gameResultList.isEmpty()) {

            CustomLogger.warn(
                    LogEventCode.GAME,
                    "FAIL",
                    LogEventReasonCode.GAME_RESULT_NOT_FOUND,
                    LogEventReasonCode.GAME_RESULT_NOT_FOUND.getMessage() + " - matchUuid: " + matchUuid,
                    userUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.GAME_RESULT_NOT_FOUND);
        }

        boolean isUserParticipant = gameResultList.stream()
                .anyMatch(gameResult -> gameResult.getParticipant().getUuid().equals(userUuid));
        if(!isUserParticipant) {

            CustomLogger.warn(
                    LogEventCode.GAME,
                    "FAIL",
                    LogEventReasonCode.NOT_GAME_MATCH_PARTICIPANT,
                    LogEventReasonCode.NOT_GAME_MATCH_PARTICIPANT.getMessage() + " - matchUuid: " + matchUuid,
                    userUuid.toString()
            );

            throw new CustomException(CustomExceptionCode.NOT_GAME_MATCH_PARTICIPANT);
        }

        List<GameMatchResultResponseDto> gameMatchResultResponseDtoList = gameResultList.stream()
                .map(GameMatchResultResponseDto::from)
                .toList();
        List<GameroomQuiz> gameroomQuizList = gameroomQuizRepository.findAllByMatchUuidOrderByRoundNumberAsc(matchUuid);
        List<GameMatchQuizResponseDto> gameMatchQuizResponseDtoList = gameroomQuizList.stream()
                .map(GameMatchQuizResponseDto::from)
                .toList();


        return GameMatchDetailResponseDto.from(matchUuid, gameResultList.get(0), gameMatchResultResponseDtoList, gameMatchQuizResponseDtoList);
    }


}
