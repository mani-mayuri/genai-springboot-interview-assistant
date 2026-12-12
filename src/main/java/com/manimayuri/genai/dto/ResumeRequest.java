package com.manimayuri.genai.dto;

import jakarta.validation.constraints.NotBlank;

public record ResumeRequest(
        @NotBlank(message = "resumeText must not be blank") String resumeText,
        @NotBlank(message = "jobDescription must not be blank") String jobDescription
) {
}
