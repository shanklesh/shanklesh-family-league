package com.example.shanklesh_family_league.prediction.precdictionRepository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.prediction.entity.LeaguePrediction;

public interface LeaguePredictionRepository
        extends JpaRepository<LeaguePrediction, Long> {

    List<LeaguePrediction>
    findByLeagueId(Long leagueId);

    List<LeaguePrediction>
    findByUserId(Long userId);
}
