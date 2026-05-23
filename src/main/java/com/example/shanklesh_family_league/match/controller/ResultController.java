package com.example.shanklesh_family_league.match.controller;


import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shanklesh_family_league.common.response.ApiResponse;
import com.example.shanklesh_family_league.match.dto.UpdateMatchResultRequest;
import com.example.shanklesh_family_league.match.service.ResultService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    @PatchMapping("/{matchId}")
    public ApiResponse<?> updateResult(
            @PathVariable Long matchId,
            @RequestBody UpdateMatchResultRequest request) {

        return ApiResponse.builder()
                .success(true)
                .message("Result updated")
                .data(resultService.updateResult(
                        matchId,
                        request))
                .build();
    }
}
