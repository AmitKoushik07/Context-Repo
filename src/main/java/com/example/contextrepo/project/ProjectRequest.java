package com.example.contextrepo.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** What a client sends to create or update a project. */
public record ProjectRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 100, message = "must be at most 100 characters")
        String name,

        @Size(max = 500, message = "must be at most 500 characters")
        String description) {
}
