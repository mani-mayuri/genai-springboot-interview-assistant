package com.manimayuri.genai.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Sends a prompt to Google Gemini (Generative AI) and returns the answer.
 * The API key comes from the GEMINI_API_KEY environment variable,
 * so it is never uploaded to GitHub.
 */
@Service
public class GeminiService {

    private final RestClient restClient = RestClient.create();
    private final String apiKey;
    private final String model;

    public GeminiService(
            @Value("${gemini.api.key:}") String apiKey,
            @Value("${gemini.model:gemini-2.5-flash}") String model) {
        this.apiKey = apiKey;
        this.model = model;
    }

    public String ask(String prompt) {
        if (apiKey == null || apiKey.isBlank()) {
            return "Demo mode: set the GEMINI_API_KEY environment variable "
                    + "to get a real Generative AI answer for: " + prompt;
        }

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(Map.of("text", prompt)))
                )
        );

        JsonNode response = restClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/"
                        + model + ":generateContent")
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        return response
                .path("candidates").get(0)
                .path("content")
                .path("parts").get(0)
                .path("text")
                .asText("No answer generated. Please try again.");
    }
}
