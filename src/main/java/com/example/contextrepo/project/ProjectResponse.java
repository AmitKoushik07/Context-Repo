package com.example.contextrepo.project;

import java.time.Instant;

/** What the API returns for a project. */
public record ProjectResponse(Long id, String name, String description, Instant createdAt) {

    public static ProjectResponse from(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getCreatedAt());
    }
}
