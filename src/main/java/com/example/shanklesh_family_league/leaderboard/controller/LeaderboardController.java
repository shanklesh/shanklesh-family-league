package com.example.shanklesh_family_league.leaderboard.controller;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.leaderboard.service.LeaderboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leaderboard")
@RequiredArgsConstructor
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    @GetMapping("/{leagueId}")
    public ApiResponse<?> leaderboard(
            @PathVariable Long leagueId) {

        return ApiResponse.builder()
                .success(true)
                .data(
                    leaderboardService
                            .getLeaderboard(leagueId)
                )
                .build();
    }
}
