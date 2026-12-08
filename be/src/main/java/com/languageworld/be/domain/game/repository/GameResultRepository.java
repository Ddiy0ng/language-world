package com.languageworld.be.domain.game.repository;

import com.languageworld.be.domain.game.entity.GameResult;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GameResultRepository extends JpaRepository<GameResult, Long> {

    @EntityGraph(attributePaths = {"learningLanguage", "level"})
    @Query("""
        SELECT gameResult
        FROM GameResult gameResult
        WHERE gameResult.participant.uuid = :uuid
            AND (
                :cursor IS NULL
                OR gameResult.id < :cursor
            )
        ORDER BY gameResult.id DESC
    """)
    Slice<GameResult> findSlice(@Param("uuid") UUID userUuid, @Param("cursor") Long cursor, Pageable pageable);

    @EntityGraph(attributePaths = {"participant", "learningLanguage", "level"})
    List<GameResult> findAllByMatchUuidOrderByGameRankAscIdAsc(UUID matchUuid);
}
