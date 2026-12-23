package com.littlezhou.PickWish.db.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "admission_record")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

//投档记录表
public class AdmissionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long schoolId;
    private Long majorId;
    private Integer year;
    private String batch;
    private String subjectType;
    private Integer minScore;
    private Integer minRank;
    private Integer planNum;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
