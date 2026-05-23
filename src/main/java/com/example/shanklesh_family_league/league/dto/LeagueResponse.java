package com.example.shanklesh_family_league.league.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LeagueResponse {

    private Long id;

    private String name;

    private Boolean active;
}
