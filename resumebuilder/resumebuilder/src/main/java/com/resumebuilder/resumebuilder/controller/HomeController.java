package com.resumebuilder.resumebuilder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resumebuilder.resumebuilder.entity.User;
import com.resumebuilder.resumebuilder.service.UserService;

import com.resumebuilder.resumebuilder.entity.Education;
import com.resumebuilder.resumebuilder.service.EducationService;

import com.resumebuilder.resumebuilder.entity.Skills;
import com.resumebuilder.resumebuilder.service.SkillsService;

import com.resumebuilder.resumebuilder.entity.Projects;
import com.resumebuilder.resumebuilder.service.ProjectsService;

import org.springframework.ui.Model;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private EducationService educationService;

    @Autowired
    private SkillsService skillsService;

    @Autowired
    private ProjectsService projectsService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/personal")
    public String personalPage() {
        return "personal";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user) {

        userService.saveUser(user);

        return "redirect:/education";
    }

    @GetMapping("/education")
    public String educationPage() {
        return "education";
    }

    @PostMapping("/saveEducation")
    public String saveEducation(@ModelAttribute Education education) {

        educationService.saveEducation(education);

        return "redirect:/skills";
    }

    @GetMapping("/skills")
    public String skillsPage() {
        return "skills";
    }

    @PostMapping("/saveSkill")
    public String saveSkill(@ModelAttribute Skills skills) {

        skillsService.saveSkill(skills);

        return "redirect:/projects";
    }

    @GetMapping("/projects")
    public String projectsPage() {
        return "projects";
    }

    @PostMapping("/saveProject")
    public String saveProject(@ModelAttribute Projects project){

        projectsService.saveProject(project);

        return "redirect:/resume";
    }

    @GetMapping("/resume")
    public String resumePage(Model model) {

        model.addAttribute("user", userService.getLatestUser());
        model.addAttribute("education", educationService.getLatestEducation());
        model.addAttribute("skills", skillsService.getLatestSkill());
        model.addAttribute("project", projectsService.getLatestProject());

        return "resume";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

}