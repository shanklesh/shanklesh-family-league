package com.example.shanklesh_family_league.match.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateMatchResultRequest {

    private Long tossWinnerTeamId;

    private Long matchWinnerTeamId;

    private Long playerOfMatchId;
}
