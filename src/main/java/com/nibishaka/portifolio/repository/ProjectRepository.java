package com.nibishaka.portifolio.repository;

import com.nibishaka.portifolio.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends MongoRepository<Project, String> {

    // 🔍 Find projects by category
    List<Project> findByCategory(String category);

    // 🔍 Search projects by title (case-insensitive partial match)
    List<Project> findByTitleContainingIgnoreCase(String title);

    // 🔍 Search projects by role (e.g., "Fullstack Developer")
    List<Project> findByRoleContainingIgnoreCase(String role);

    // 🔍 Search by technology (if tech list contains keyword)
    List<Project> findByTechContainingIgnoreCase(String tech);
}
