package com.resumebuilder.resumebuilder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.resumebuilder.resumebuilder.entity.Education;

public interface EducationRepository extends JpaRepository<Education, Long> {
    Education findTopByOrderByIdDesc();
}