package com.example.shanklesh_family_league.prediction.service;

import com.example.shanklesh_family_league.prediction.dto.CreateMatchPredictionRequest;
import com.example.shanklesh_family_league.prediction.entity.MatchPrediction;

public interface MatchPredictionService {

    MatchPrediction createPrediction(
            CreateMatchPredictionRequest request);
}
