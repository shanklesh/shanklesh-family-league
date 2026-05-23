package com.example.shanklesh_family_league.match.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMatchRequest {

    private Long leagueId;

    private Long team1Id;

    private Long team2Id;

    private LocalDateTime startTime;
}
