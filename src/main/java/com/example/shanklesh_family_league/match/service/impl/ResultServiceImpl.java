package com.example.shanklesh_family_league.match.service.impl;

import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.leaderboard.service.LeaderboardService;
import com.example.shanklesh_family_league.match.dto.UpdateMatchResultRequest;
import com.example.shanklesh_family_league.match.entity.Match;
import com.example.shanklesh_family_league.match.repository.MatchRepository;
import com.example.shanklesh_family_league.match.service.ResultService;
import com.example.shanklesh_family_league.player.entity.Player;
import com.example.shanklesh_family_league.player.repository.PlayerRepository;
import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.team.repository.TeamRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResultServiceImpl implements ResultService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final LeaderboardService leaderboardService;

    @Override
    public Match updateResult(
            Long matchId,
            UpdateMatchResultRequest request) {

        Match match = matchRepository.findById(matchId)
                .orElseThrow(() ->
                        new RuntimeException("Match not found"));

        Team tossWinner = teamRepository.findById(
                request.getTossWinnerTeamId()
        ).orElseThrow();

        Team matchWinner = teamRepository.findById(
                request.getMatchWinnerTeamId()
        ).orElseThrow();

        Player player = playerRepository.findById(
                request.getPlayerOfMatchId()
        ).orElseThrow();

        match.setTossWinner(tossWinner);
        match.setMatchWinner(matchWinner);
        match.setPlayerOfMatch(player);
        match.setResultUpdated(true);

        Match savedMatch = matchRepository.save(match);

        leaderboardService.calculateLeaderboard(
                match.getLeague().getId());

        return savedMatch;
    }
}
