package com.resumebuilder.resumebuilder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumebuilder.resumebuilder.entity.Skills;
import com.resumebuilder.resumebuilder.repository.SkillsRepository;

@Service
public class SkillsService {

    @Autowired
    private SkillsRepository skillsRepository;

    public void saveSkill(Skills skills) {
        skillsRepository.save(skills);
    }

    public Skills getLatestSkill() {
        return skillsRepository.findTopByOrderByIdDesc();
    }

}