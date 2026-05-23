package com.example.shanklesh_family_league.player.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shanklesh_family_league.player.entity.Player;

public interface PlayerRepository
        extends JpaRepository<Player, Long> {

    List<Player> findByTeamId(Long teamId);
}
