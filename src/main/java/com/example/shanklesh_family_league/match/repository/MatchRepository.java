package com.example.shanklesh_family_league.match.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.match.entity.Match;

public interface MatchRepository
        extends JpaRepository<Match, Long> {

    List<Match> findByLeagueId(Long leagueId);

    List<Match> findByStartTimeAfter(LocalDateTime now);
}
