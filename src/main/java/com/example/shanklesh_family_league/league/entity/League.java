package com.example.shanklesh_family_league.league.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.example.shanklesh_family_league.common.entity.BaseEntity;
import com.example.shanklesh_family_league.match.entity.Match;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "leagues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class League extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Boolean active;

    @OneToMany(mappedBy = "league",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Match> matches;
}
