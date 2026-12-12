package com.manimayuri.genai.controller;

import com.manimayuri.genai.dto.AiRequest;
import com.manimayuri.genai.dto.AiResponse;
import com.manimayuri.genai.dto.InterviewRequest;
import com.manimayuri.genai.dto.ResumeRequest;
import com.manimayuri.genai.service.GeminiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final GeminiService geminiService;

    public AiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "GenAI Spring Boot application is running");
    }

    /** General chat: send any prompt, get an AI answer. */
    @PostMapping("/chat")
    public AiResponse chat(@Valid @RequestBody AiRequest request) {
        return new AiResponse(geminiService.ask(request.prompt()));
    }

    /** Generate interview questions for a role and skill set. */
    @PostMapping("/interview-questions")
    public AiResponse interviewQuestions(@Valid @RequestBody InterviewRequest request) {
        String level = request.level() == null || request.level().isBlank()
                ? "fresher" : request.level();

        String prompt = """
                You are an interview preparation assistant.
                Generate 10 interview questions with short model answers.
                Role: %s
                Skills: %s
                Level: %s
                Use simple English and real-time examples.
                """.formatted(request.role(), request.skills(), level);

        return new AiResponse(geminiService.ask(prompt));
    }

    /** Compare a resume with a job description and give feedback. */
    @PostMapping("/resume-feedback")
    public AiResponse resumeFeedback(@Valid @RequestBody ResumeRequest request) {
        String prompt = """
                You are a career assistant for a fresher.
                Compare this resume with the job description.
                Give: 1) Match summary 2) Strengths 3) Missing skills
                4) Resume improvement suggestions 5) Five interview questions.
                Do not invent experience that is not in the resume.

                Resume:
                %s

                Job description:
                %s
                """.formatted(request.resumeText(), request.jobDescription());

        return new AiResponse(geminiService.ask(prompt));
    }
}
