package com.example.shanklesh_family_league.league.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.league.dto.CreateLeagueRequest;
import com.example.shanklesh_family_league.league.service.LeagueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/leagues")
@RequiredArgsConstructor
public class LeagueController {

    private final LeagueService leagueService;

    @PostMapping
    public ApiResponse<?> createLeague(
            @RequestBody CreateLeagueRequest request) {

        return ApiResponse.builder()
                .success(true)
                .message("League created")
                .data(leagueService.createLeague(request))
                .build();
    }

    @GetMapping
    public ApiResponse<?> getAllLeagues() {

        return ApiResponse.builder()
                .success(true)
                .data(leagueService.getAllLeagues())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<?> getLeague(
            @PathVariable Long id) {

        return ApiResponse.builder()
                .success(true)
                .data(leagueService.getLeague(id))
                .build();
    }
}
