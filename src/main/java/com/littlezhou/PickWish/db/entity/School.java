package com.littlezhou.PickWish.db.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "school")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
//院校表
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String schoolName;
    private String city;
    private Boolean is985;
    private Boolean is211;
    private Boolean isDoubleFirst;
    private String batch;

    private LocalDateTime localDateTime;
    private LocalDateTime updateTime;
}
