package com.littlezhou.PickWish.db.service;

import com.littlezhou.PickWish.db.entity.School;
import com.littlezhou.PickWish.db.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SchoolService {
    private final SchoolRepository schoolRepository;

    public Optional<School> findById(Long id){
        return schoolRepository.findById(id);
    }
}
