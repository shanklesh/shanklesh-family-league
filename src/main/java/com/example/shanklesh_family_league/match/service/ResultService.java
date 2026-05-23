package com.example.shanklesh_family_league.match.service;

import com.example.shanklesh_family_league.match.dto.UpdateMatchResultRequest;
import com.example.shanklesh_family_league.match.entity.Match;

public interface ResultService {

    Match updateResult(
            Long matchId,
            UpdateMatchResultRequest request
    );
}
