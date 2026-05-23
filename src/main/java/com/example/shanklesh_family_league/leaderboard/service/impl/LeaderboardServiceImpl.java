package com.example.shanklesh_family_league.leaderboard.service.impl;


import java.util.List;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.leaderboard.entity.Leaderboard;
import com.example.shanklesh_family_league.leaderboard.repository.LeaderboardRepository;
import com.example.shanklesh_family_league.leaderboard.service.LeaderboardService;
import com.example.shanklesh_family_league.prediction.entity.MatchPrediction;
import com.example.shanklesh_family_league.prediction.precdictionRepository.MatchPredictionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaderboardServiceImpl
        implements LeaderboardService {

    private final MatchPredictionRepository predictionRepository;
    private final LeaderboardRepository leaderboardRepository;

    @Override
    @Async
    public void calculateLeaderboard(Long leagueId) {

        List<MatchPrediction> predictions =
                predictionRepository.findAll();

        for (MatchPrediction prediction : predictions) {

            int points = 0;

            if(prediction.getPredictedTossWinner()
                    .getId()
                    .equals(prediction.getMatch()
                            .getTossWinner()
                            .getId())) {

                points += 5;
            }

            if(prediction.getPredictedMatchWinner()
                    .getId()
                    .equals(prediction.getMatch()
                            .getMatchWinner()
                            .getId())) {

                points += 10;
            }

            if(prediction.getPredictedPlayerOfMatch()
                    .getId()
                    .equals(prediction.getMatch()
                            .getPlayerOfMatch()
                            .getId())) {

                points += 15;
            }

            prediction.setPointsEarned(points);

            Leaderboard leaderboard =
                    leaderboardRepository
                            .findByLeagueIdAndUserId(
                                    prediction.getMatch()
                                            .getLeague()
                                            .getId(),

                                    prediction.getUser()
                                            .getId()
                            )
                            .orElse(
                                    Leaderboard.builder()
                                            .league(
                                                    prediction
                                                            .getMatch()
                                                            .getLeague()
                                            )
                                            .user(
                                                    prediction
                                                            .getUser()
                                            )
                                            .totalPoints(0)
                                            .build()
                            );

            leaderboard.setTotalPoints(
                    leaderboard.getTotalPoints()
                            + points);

            leaderboardRepository.save(leaderboard);
        }
    }

    @Override
    public List<Leaderboard> getLeaderboard(
            Long leagueId) {

        return leaderboardRepository
                .findByLeagueIdOrderByTotalPointsDesc(
                        leagueId);
    }
}
