package com.example.shanklesh_family_league.league.service;

import java.util.List;

import com.example.shanklesh_family_league.league.dto.CreateLeagueRequest;
import com.example.shanklesh_family_league.league.dto.LeagueResponse;

public interface LeagueService {

    LeagueResponse createLeague(CreateLeagueRequest request);

    List<LeagueResponse> getAllLeagues();

    LeagueResponse getLeague(Long id);
}
