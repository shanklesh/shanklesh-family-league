package com.example.shanklesh_family_league.leaderboard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.leaderboard.entity.Leaderboard;

public interface LeaderboardRepository
        extends JpaRepository<Leaderboard, Long> {

    List<Leaderboard>
    findByLeagueIdOrderByTotalPointsDesc(
            Long leagueId
    );

    Optional<Leaderboard>
    findByLeagueIdAndUserId(
            Long leagueId,
            Long userId
    );
}
