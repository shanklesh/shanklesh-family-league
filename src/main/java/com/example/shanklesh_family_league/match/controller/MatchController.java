package com.example.shanklesh_family_league.match.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.match.dto.CreateMatchRequest;
import com.example.shanklesh_family_league.match.service.MatchService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @PostMapping
    public ApiResponse<?> create(
            @RequestBody CreateMatchRequest request) {

        return ApiResponse.builder()
                .success(true)
                .message("Match created")
                .data(matchService.createMatch(request))
                .build();
    }

    @GetMapping("/league/{leagueId}")
    public ApiResponse<?> getLeagueMatches(
            @PathVariable Long leagueId) {

        return ApiResponse.builder()
                .success(true)
                .data(matchService.getLeagueMatches(leagueId))
                .build();
    }
}
