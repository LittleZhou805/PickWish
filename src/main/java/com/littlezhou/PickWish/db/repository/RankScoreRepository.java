package com.littlezhou.PickWish.db.repository;

import com.littlezhou.PickWish.db.entity.RankScore;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RankScoreRepository extends JpaRepository<RankScore,Long>{
    /*
    java8引入的Optional优雅的解决空指针，这里返回的结果可能会是唯一或不存在
     */
    Optional<RankScore> findByYearAndSubjectTypeAndScore(Integer year,String subjectType,Integer score);
    Optional<RankScore> findByYearAndSubjectTypeAndScoreRank(Integer year,String subjectType,Integer scoreRank);

}
