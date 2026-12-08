package com.languageworld.be.domain.game.controller;

import com.languageworld.be.domain.game.dto.response.GameMatchDetailResponseDto;
import com.languageworld.be.domain.game.dto.response.GameResultCursorResponseDto;
import com.languageworld.be.domain.game.service.GameResultService;
import com.languageworld.be.global.auth.entity.CustomPrincipal;
import com.languageworld.be.global.response.ApiResponse;
import com.languageworld.be.global.response.ResponseEntityUtil;
import com.languageworld.be.global.response.enumGroup.SuccessCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/gameResults")
public class GameResultController {

    private final GameResultService gameResultService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<GameResultCursorResponseDto>> findMyGameResultList(@AuthenticationPrincipal CustomPrincipal customPrincipal,
                                                                                         @RequestParam(required = false) Long cursor) {

        GameResultCursorResponseDto gameResultCursorResponseDto = gameResultService.findGameResultList(customPrincipal, cursor);

        return ResponseEntityUtil.success(SuccessCode.GAME_RESULT_LIST_FIND_SUCCESS, gameResultCursorResponseDto);
    }

    // 매치 상세: 순위표 + 출제 단어(ADMIN, USER)
    @GetMapping("/{matchUuid}")
    public ResponseEntity<ApiResponse<GameMatchDetailResponseDto>> findGameMatchDetail(@AuthenticationPrincipal CustomPrincipal customPrincipal,
                                                                                       @PathVariable UUID matchUuid) {

        GameMatchDetailResponseDto gameMatchDetailResponseDto = gameResultService.findGameMatchDetail(customPrincipal, matchUuid);

        return ResponseEntityUtil.success(SuccessCode.GAME_MATCH_DETAIL_FIND_SUCCESS, gameMatchDetailResponseDto);
    }
}
