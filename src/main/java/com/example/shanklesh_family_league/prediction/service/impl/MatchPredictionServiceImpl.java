package com.example.shanklesh_family_league.prediction.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.shanklesh_family_league.match.entity.Match;
import com.example.shanklesh_family_league.match.repository.MatchRepository;
import com.example.shanklesh_family_league.player.entity.Player;
import com.example.shanklesh_family_league.player.repository.PlayerRepository;
import com.example.shanklesh_family_league.prediction.dto.CreateMatchPredictionRequest;
import com.example.shanklesh_family_league.prediction.entity.MatchPrediction;
import com.example.shanklesh_family_league.prediction.precdictionRepository.MatchPredictionRepository;
import com.example.shanklesh_family_league.prediction.service.MatchPredictionService;
import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.team.repository.TeamRepository;
import com.example.shanklesh_family_league.user.entity.User;
import com.example.shanklesh_family_league.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MatchPredictionServiceImpl
        implements MatchPredictionService {

    private final MatchRepository matchRepository;
    private final UserRepository userRepository;
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final MatchPredictionRepository predictionRepository;

    @Override
    public MatchPrediction createPrediction(
            CreateMatchPredictionRequest request) {

        Match match = matchRepository.findById(
                request.getMatchId()
        ).orElseThrow(() ->
                new RuntimeException("Match not found"));

        LocalDateTime closeTime =
                match.getStartTime().minusHours(1);

        if(LocalDateTime.now().isAfter(closeTime)) {

            throw new RuntimeException(
                    "Prediction window closed");
        }

        boolean exists =
                predictionRepository
                        .findByUserIdAndMatchId(
                                request.getUserId(),
                                request.getMatchId())
                        .isPresent();

        if(exists) {
            throw new RuntimeException(
                    "Prediction already submitted");
        }

        User user = userRepository.findById(
                request.getUserId()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        Team tossWinner = teamRepository.findById(
                request.getTossWinnerTeamId()
        ).orElseThrow();

        Team matchWinner = teamRepository.findById(
                request.getMatchWinnerTeamId()
        ).orElseThrow();

        Player player = playerRepository.findById(
                request.getPlayerOfMatchId()
        ).orElseThrow();

        MatchPrediction prediction =
                MatchPrediction.builder()
                        .user(user)
                        .match(match)
                        .predictedTossWinner(tossWinner)
                        .predictedMatchWinner(matchWinner)
                        .predictedPlayerOfMatch(player)
                        .pointsEarned(0)
                        .build();

        return predictionRepository.save(prediction);
    }
}
