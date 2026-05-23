package com.example.shanklesh_family_league.team.entity;

import com.example.shanklesh_family_league.common.entity.BaseEntity;
import com.example.shanklesh_family_league.player.entity.Player;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Team extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String shortName;

    @OneToMany(mappedBy = "team",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Player> players;
}
