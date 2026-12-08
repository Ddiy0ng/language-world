package com.languageworld.be.domain.game.repository;

import com.languageworld.be.domain.game.entity.GameroomQuiz;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GameroomQuizRepository extends JpaRepository<GameroomQuiz, Long> {

    @EntityGraph(attributePaths = {"vocabMeaning"})
    List<GameroomQuiz> findAllByMatchUuidOrderByRoundNumberAsc(UUID matchUuid);
}
