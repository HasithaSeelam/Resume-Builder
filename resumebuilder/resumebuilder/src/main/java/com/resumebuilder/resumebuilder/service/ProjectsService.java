package com.resumebuilder.resumebuilder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumebuilder.resumebuilder.entity.Projects;
import com.resumebuilder.resumebuilder.repository.ProjectsRepository;

@Service
public class ProjectsService {

    @Autowired
    private ProjectsRepository projectsRepository;

    public void saveProject(Projects project) {
        projectsRepository.save(project);
    }

    public Projects getLatestProject() {
        return projectsRepository.findTopByOrderByIdDesc();
    }
}