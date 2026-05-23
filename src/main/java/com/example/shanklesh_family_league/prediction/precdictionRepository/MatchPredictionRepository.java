package com.example.shanklesh_family_league.prediction.precdictionRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.prediction.entity.MatchPrediction;

public interface MatchPredictionRepository
        extends JpaRepository<MatchPrediction, Long> {

    Optional<MatchPrediction>
    findByUserIdAndMatchId(Long userId, Long matchId);

    List<MatchPrediction>
    findByMatchId(Long matchId);
}
