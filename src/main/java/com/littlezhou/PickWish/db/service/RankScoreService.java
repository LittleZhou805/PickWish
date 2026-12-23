package com.littlezhou.PickWish.db.service;

import com.littlezhou.PickWish.db.entity.RankScore;
import com.littlezhou.PickWish.db.repository.RankScoreRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RankScoreService {

    private RankScoreRepository rankScoreRepository;

    public Optional<RankScore> getByScore(Integer year,String subjectType,Integer score){
        return rankScoreRepository.findByYearAndSubjectTypeAndScore(year,subjectType,score);
    }

    public Optional<RankScore> getByRank(Integer year,String subjectType,Integer scoreRank){
        return  rankScoreRepository.findByYearAndSubjectTypeAndScoreRank(year,subjectType,scoreRank);
    }
}
