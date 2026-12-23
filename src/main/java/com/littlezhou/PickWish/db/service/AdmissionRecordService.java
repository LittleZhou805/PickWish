package com.littlezhou.PickWish.db.service;

import com.littlezhou.PickWish.db.entity.AdmissionRecord;
import com.littlezhou.PickWish.db.repository.AdmissionRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdmissionRecordService {

    private AdmissionRecordRepository admissionRecordRepository;

    public List<AdmissionRecord> getRecord(Long schoolId,Integer year,String subjectType){
        return admissionRecordRepository.findBySchoolIdAndYearAndSubjectType(schoolId,year,subjectType);
    }
}
