package com.example.shanklesh_family_league.league.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.league.dto.CreateLeagueRequest;
import com.example.shanklesh_family_league.league.dto.LeagueResponse;
import com.example.shanklesh_family_league.league.entity.League;
import com.example.shanklesh_family_league.league.repository.LeagueRepository;
import com.example.shanklesh_family_league.league.service.LeagueService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeagueServiceImpl implements LeagueService {

    private final LeagueRepository leagueRepository;

    @Override
    public LeagueResponse createLeague(
            CreateLeagueRequest request) {

        League league = League.builder()
                .name(request.getName())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .active(true)
                .build();

        leagueRepository.save(league);

        return LeagueResponse.builder()
                .id(league.getId())
                .name(league.getName())
                .active(league.getActive())
                .build();
    }

    @Override
    public List<LeagueResponse> getAllLeagues() {

        return leagueRepository.findAll()
                .stream()
                .map(league -> LeagueResponse.builder()
                        .id(league.getId())
                        .name(league.getName())
                        .active(league.getActive())
                        .build())
                .toList();
    }

    @Override
    public LeagueResponse getLeague(Long id) {

        League league = leagueRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("League not found"));

        return LeagueResponse.builder()
                .id(league.getId())
                .name(league.getName())
                .active(league.getActive())
                .build();
    }
}
