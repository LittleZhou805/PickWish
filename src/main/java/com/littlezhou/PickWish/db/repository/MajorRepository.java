package com.littlezhou.PickWish.db.repository;

import com.littlezhou.PickWish.db.entity.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MajorRepository extends JpaRepository<Major,Long>{
    // 根据学校ID查询该学校下的所有专业列表
    List<Major> findBySchoolId(Long schoolId);
}
