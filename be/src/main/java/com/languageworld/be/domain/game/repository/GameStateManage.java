package com.languageworld.be.domain.game.repository;

import com.languageworld.be.domain.game.entity.GameState;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// 서버 메모리에서 관리하는 게임방 상태들(게임방은 DB에 저장하지 않음)
@Component
@Getter
public class GameStateManage {

    // gameroomId → 게임방 상태
    private final Map<Long, GameState> gameStateMap = new ConcurrentHashMap<>();

    // 방 id: 메모리에서 방 구분용(서버 재시작 시 1부터 다시)
    private final AtomicLong gameroomIdSequence = new AtomicLong(0);

    public Long nextGameroomId() {return gameroomIdSequence.incrementAndGet();}

    public Optional<GameState> findOptionalGameState(Long gameroomId) {return Optional.ofNullable(gameStateMap.get(gameroomId));}

    // 모든 방(가득 찬 방 포함, WAIT, STARTED 모두), 최근 방 먼저
    public List<GameState> findGameStateList() {
        return gameStateMap.values().stream()
                .sorted(Comparator.comparing(GameState::getGameroomId).reversed())
                .toList();
    }

    // 사용자가 참여 중인 방: 모든 방을 돌며 참가자 Map에서 확인
    public Optional<Long> findGameroomIdByUserUuid(UUID userUuid) {
        return gameStateMap.values().stream()
                .filter(gameState -> gameState.contains(userUuid))
                .map(GameState::getGameroomId)
                .findFirst();
    }
}
