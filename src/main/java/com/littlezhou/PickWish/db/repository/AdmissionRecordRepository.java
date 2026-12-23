package com.littlezhou.PickWish.db.repository;

import com.littlezhou.PickWish.db.entity.AdmissionRecord;
import com.littlezhou.PickWish.db.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord,Long>{
    List<AdmissionRecord> findBySchoolIdAndYearAndSubjectType(Long schoolId, Integer year, String subjectType);
}
