package com.example.shanklesh_family_league.prediction.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.prediction.dto.CreateMatchPredictionRequest;
import com.example.shanklesh_family_league.prediction.service.MatchPredictionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/predictions")
@RequiredArgsConstructor
public class PredictionController {

    private final MatchPredictionService predictionService;

    @PostMapping("/match")
    public ApiResponse<?> createPrediction(
            @RequestBody
            CreateMatchPredictionRequest request) {

        return ApiResponse.builder()
                .success(true)
                .message("Prediction submitted")
                .data(
                    predictionService
                            .createPrediction(request)
                )
                .build();
    }
}
