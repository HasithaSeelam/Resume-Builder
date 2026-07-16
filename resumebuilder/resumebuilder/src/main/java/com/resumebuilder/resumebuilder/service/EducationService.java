package com.resumebuilder.resumebuilder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumebuilder.resumebuilder.entity.Education;
import com.resumebuilder.resumebuilder.repository.EducationRepository;

@Service
public class EducationService {

    @Autowired
    private EducationRepository educationRepository;

    public void saveEducation(Education education) {
        educationRepository.save(education);
    }

    public Education getLatestEducation() {
        return educationRepository.findTopByOrderByIdDesc();
    }

}