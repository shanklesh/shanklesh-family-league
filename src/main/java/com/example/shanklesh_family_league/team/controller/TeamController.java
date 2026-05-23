package com.example.shanklesh_family_league.team.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.team.service.TeamService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    public ApiResponse<?> create(
            @RequestBody Team team) {

        return ApiResponse.builder()
                .success(true)
                .message("Team created")
                .data(teamService.createTeam(team))
                .build();
    }

    @GetMapping
    public ApiResponse<?> all() {

        return ApiResponse.builder()
                .success(true)
                .data(teamService.getAllTeams())
                .build();
    }
}
