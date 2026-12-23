package com.littlezhou.PickWish.db.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "rank_score")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
//一分一段表
public class RankScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer year;
    private String subjectType;
    private Integer score;
    private Integer scoreRank;
    private Integer peopleCount;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
