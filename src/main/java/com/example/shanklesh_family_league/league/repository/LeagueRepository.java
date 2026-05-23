package com.example.shanklesh_family_league.league.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.league.entity.League;

public interface LeagueRepository
        extends JpaRepository<League, Long> {
}