package com.example.shanklesh_family_league.team.service;

import java.util.List;

import com.example.shanklesh_family_league.team.entity.Team;

public interface TeamService {

    Team createTeam(Team team);

    List<Team> getAllTeams();
}