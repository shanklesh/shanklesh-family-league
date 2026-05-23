package com.example.shanklesh_family_league.match.service;

import java.util.List;

import com.example.shanklesh_family_league.match.dto.CreateMatchRequest;
import com.example.shanklesh_family_league.match.entity.Match;

public interface MatchService {

    Match createMatch(CreateMatchRequest request);

    List<Match> getLeagueMatches(Long leagueId);
}
