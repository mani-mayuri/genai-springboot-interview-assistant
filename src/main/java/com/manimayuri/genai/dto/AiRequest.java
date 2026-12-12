package com.manimayuri.genai.dto;

import jakarta.validation.constraints.NotBlank;

public record AiRequest(
        @NotBlank(message = "prompt must not be blank") String prompt
) {
}
