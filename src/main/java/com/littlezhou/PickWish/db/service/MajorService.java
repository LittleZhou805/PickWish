package com.littlezhou.PickWish.db.service;

import com.littlezhou.PickWish.db.entity.Major;
import com.littlezhou.PickWish.db.repository.MajorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MajorService {

    private final MajorRepository majorRepository;

    public List<Major> findBySchoolId(Long schoolId){
        return majorRepository.findBySchoolId(schoolId);
    }
}
