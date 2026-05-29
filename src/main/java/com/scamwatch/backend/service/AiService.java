package com.scamwatch.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class AiService {

    @Value("${claude.api.key}")
    private String apiKey;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String[] analyzeScamReport(String description, String scamType) {
        try {
            String prompt = "Analyze this scam report and respond in exactly this format:\n" +
                    "RISK_SCORE: [number 1-10]\n" +
                    "SUMMARY: [one sentence summary in simple English]\n\n" +
                    "Scam Type: " + scamType + "\n" +
                    "Description: " + description;

            String requestBody = objectMapper.writeValueAsString(new java.util.HashMap<>() {{
                put("model", "claude-sonnet-4-20250514");
                put("max_tokens", 200);
                put("messages", new java.util.ArrayList<>() {{
                    add(new java.util.HashMap<>() {{
                        put("role", "user");
                        put("content", prompt);
                    }});
                }});
            }});

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.anthropic.com/v1/messages"))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", apiKey)
                    .header("anthropic-version", "2023-06-01")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = httpClient
                    .send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode root = objectMapper.readTree(response.body());
            String text = root.path("content")
                    .get(0)
                    .path("text")
                    .asText();

            // Parse response
            String riskScore = "5";
            String summary = "Scam report submitted for review.";

            for (String line : text.split("\n")) {
                if (line.startsWith("RISK_SCORE:")) {
                    riskScore = line.replace("RISK_SCORE:", "").trim();
                }
                if (line.startsWith("SUMMARY:")) {
                    summary = line.replace("SUMMARY:", "").trim();
                }
            }

            return new String[]{riskScore, summary};

        } catch (Exception e) {
            // If AI fails, return defaults — don't break the report submission
            return new String[]{"5", "Scam report submitted for review."};
        }
    }
}