package com.example.shanklesh_family_league.team.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.team.repository.TeamRepository;
import com.example.shanklesh_family_league.team.service.TeamService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    @Override
    public Team createTeam(Team team) {

        return teamRepository.save(team);
    }

    @Override
    public List<Team> getAllTeams() {

        return teamRepository.findAll();
    }
}