package com.resumebuilder.resumebuilder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resumebuilder.resumebuilder.entity.Projects;

public interface ProjectsRepository extends JpaRepository<Projects, Long> {
    Projects findTopByOrderByIdDesc();
}