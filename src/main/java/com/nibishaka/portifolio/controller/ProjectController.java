package com.nibishaka.portifolio.controller;



import com.nibishaka.portifolio.model.Project;
import com.nibishaka.portifolio.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*") // Allow frontend access
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project addProject(@RequestBody Project project) {
        return projectService.addProject(project);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable String id) {
        return projectService.getProjectById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable String id, @RequestBody Project project) {
        return projectService.updateProject(id, project);
    }


    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable String id) {
        projectService.deleteProject(id);
    }


    @GetMapping("/category/{category}")
    public List<Project> getProjectsByCategory(@PathVariable String category) {
        return projectService.getProjectsByCategory(category);
    }


    @GetMapping("/search/title")
    public List<Project> searchProjectsByTitle(@RequestParam String title) {
        return projectService.searchProjectsByTitle(title);
    }

    @GetMapping("/search/tech")
    public List<Project> searchProjectsByTech(@RequestParam String tech) {
        return projectService.searchProjectsByTech(tech);
    }

    @GetMapping("/search/role")
    public List<Project> searchProjectsByRole(@RequestParam String role) {
        return projectService.searchProjectsByRole(role);
    }
}
