package com.example.shanklesh_family_league.team.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.team.entity.Team;

public interface TeamRepository
        extends JpaRepository<Team, Long> {

    Optional<Team> findByName(String name);

    boolean existsByName(String name);
}
