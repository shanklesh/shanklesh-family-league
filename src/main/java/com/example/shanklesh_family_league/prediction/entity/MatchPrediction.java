package com.example.shanklesh_family_league.prediction.entity;

import com.example.shanklesh_family_league.common.entity.BaseEntity;
import com.example.shanklesh_family_league.match.entity.Match;
import com.example.shanklesh_family_league.player.entity.Player;
import com.example.shanklesh_family_league.team.entity.Team;
import com.example.shanklesh_family_league.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "match_predictions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatchPrediction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id")
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "predicted_toss_winner")
    private Team predictedTossWinner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "predicted_match_winner")
    private Team predictedMatchWinner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "predicted_player_of_match")
    private Player predictedPlayerOfMatch;

    private Integer pointsEarned;
}
