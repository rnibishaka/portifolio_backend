package com.nibishaka.portifolio.service;


import com.nibishaka.portifolio.model.Project;
import com.nibishaka.portifolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // 🟢 Add a new project
    public Project addProject(Project project) {
        // Set defaults if missing
        if (project.getLiveDemoLink() == null || project.getLiveDemoLink().isBlank()) {
            project.setLiveDemoLink("#");
        }
        if (project.getGithubLink() == null || project.getGithubLink().isBlank()) {
            project.setGithubLink("#");
        }
        if (project.getGradient() == null || project.getGradient().isBlank()) {
            project.setGradient("from-purple-500/20 to-blue-500/20");
        }

        return projectRepository.save(project);
    }

    // 🟢 Update an existing project
    public Project updateProject(String id, Project project) {
        Project existing = projectRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Project not found with id: " + id)
        );

        existing.setTitle(project.getTitle());
        existing.setDescription(project.getDescription());
        existing.setRole(project.getRole());
        existing.setTech(project.getTech());
        existing.setCategory(project.getCategory());
        existing.setLiveDemoLink(
                (project.getLiveDemoLink() == null || project.getLiveDemoLink().isBlank()) ? "#" : project.getLiveDemoLink()
        );
        existing.setGithubLink(
                (project.getGithubLink() == null || project.getGithubLink().isBlank()) ? "#" : project.getGithubLink()
        );
        existing.setGradient(
                (project.getGradient() == null || project.getGradient().isBlank()) ? "from-purple-500/20 to-blue-500/20" : project.getGradient()
        );

        return projectRepository.save(existing);
    }

    // 🟢 Delete project by ID
    public void deleteProject(String id) {
        projectRepository.deleteById(id);
    }

    // 🟢 Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // 🟢 Get single project by ID
    public Optional<Project> getProjectById(String id) {
        return projectRepository.findById(id);
    }

    // 🟢 Get projects by category
    public List<Project> getProjectsByCategory(String category) {
        return projectRepository.findByCategory(category);
    }

    // 🟢 Search projects by title
    public List<Project> searchProjectsByTitle(String title) {
        return projectRepository.findByTitleContainingIgnoreCase(title);
    }

    // 🟢 Search projects by tech
    public List<Project> searchProjectsByTech(String tech) {
        return projectRepository.findByTechContainingIgnoreCase(tech);
    }

    // 🟢 Search projects by role
    public List<Project> searchProjectsByRole(String role) {
        return projectRepository.findByRoleContainingIgnoreCase(role);
    }
}
