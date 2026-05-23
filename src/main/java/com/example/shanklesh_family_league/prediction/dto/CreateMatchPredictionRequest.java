package com.example.shanklesh_family_league.prediction.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateMatchPredictionRequest {

    private Long userId;

    private Long matchId;

    private Long tossWinnerTeamId;

    private Long matchWinnerTeamId;

    private Long playerOfMatchId;
}