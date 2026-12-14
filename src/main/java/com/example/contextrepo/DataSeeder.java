package com.example.contextrepo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.contextrepo.project.Project;
import com.example.contextrepo.project.ProjectRepository;

/** Adds two sample projects on startup so the API has something to show. */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ProjectRepository projectRepository;

    public DataSeeder(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public void run(String... args) {
        if (projectRepository.count() > 0) {
            return;
        }
        projectRepository.save(newProject("Sample Project A", "A sample project to explore the API."));
        projectRepository.save(newProject("Sample Project B", "Another sample project."));
    }

    private Project newProject(String name, String description) {
        Project project = new Project();
        project.setName(name);
        project.setDescription(description);
        return project;
    }
}
