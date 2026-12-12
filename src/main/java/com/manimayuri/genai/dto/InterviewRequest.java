package com.manimayuri.genai.dto;

import jakarta.validation.constraints.NotBlank;

public record InterviewRequest(
        @NotBlank(message = "role must not be blank") String role,
        @NotBlank(message = "skills must not be blank") String skills,
        String level
) {
}
