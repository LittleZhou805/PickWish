package com.littlezhou.PickWish.db.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "major")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
//专业表
public class Major {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long schoolId;
    private String majorName;
    private String majorNode;
    private String subjectRequirement;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
