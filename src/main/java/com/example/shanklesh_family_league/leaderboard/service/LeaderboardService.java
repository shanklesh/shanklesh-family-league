package com.example.shanklesh_family_league.leaderboard.service;


import java.util.List;

import com.example.shanklesh_family_league.leaderboard.entity.Leaderboard;

public interface LeaderboardService {

    void calculateLeaderboard(Long leagueId);

    List<Leaderboard> getLeaderboard(Long leagueId);
}
