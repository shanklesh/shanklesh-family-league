package com.example.shanklesh_family_league.match.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.league.entity.League;
import com.example.shanklesh_family_league.league.repository.LeagueRepository;
import com.example.shanklesh_family_league.match.dto.CreateMatchRequest;
import com.example.shanklesh_family_league.match.entity.Match;
import com.example.shanklesh_family_league.match.repository.MatchRepository;
import com.example.shanklesh_family_league.match.service.MatchService;
import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.team.repository.TeamRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private final LeagueRepository leagueRepository;
    private final TeamRepository teamRepository;

    @Override
    public Match createMatch(CreateMatchRequest request) {

        League league = leagueRepository.findById(
                request.getLeagueId()
        ).orElseThrow(() ->
                new RuntimeException("League not found"));

        Team team1 = teamRepository.findById(
                request.getTeam1Id()
        ).orElseThrow(() ->
                new RuntimeException("Team1 not found"));

        Team team2 = teamRepository.findById(
                request.getTeam2Id()
        ).orElseThrow(() ->
                new RuntimeException("Team2 not found"));

        Match match = Match.builder()
                .league(league)
                .team1(team1)
                .team2(team2)
                .startTime(request.getStartTime())
                .resultUpdated(false)
                .build();

        return matchRepository.save(match);
    }

    @Override
    public List<Match> getLeagueMatches(Long leagueId) {

        return matchRepository.findByLeagueId(leagueId);
    }
}
