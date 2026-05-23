package com.example.shanklesh_family_league.league.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateLeagueRequest {

    private String name;

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
