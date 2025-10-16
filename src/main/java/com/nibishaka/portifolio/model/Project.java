package com.nibishaka.portifolio.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

import java.util.List;

@Document(collection = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    private String id;

    private String title;
    private String description;
    private String role;
    private List<String> tech;

    private String liveDemoLink = "#";
    private String githubLink = "#";
    private String category;
    private String gradient = "from-purple-500/20 to-blue-500/20";

}
