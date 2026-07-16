package com.resumebuilder.resumebuilder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.resumebuilder.resumebuilder.entity.Skills;

public interface SkillsRepository extends JpaRepository<Skills, Long> {
    Skills findTopByOrderByIdDesc();
}