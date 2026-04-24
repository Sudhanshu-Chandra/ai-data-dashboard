package com.ai.dashboard.data_analyst_dashboard.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .build();

    public String askAI(String userQuestion) {
        String systemPrompt = """
                You are an AI data analyst assistant.
                Convert the user's natural language question into a structured JSON response.
                Always respond in this exact JSON format:
                {
                  "action": "one of: GET_ALL, FILTER_SALARY, FILTER_AGE, AVG_SALARY, COUNT, TOTAL_SALARY, GROUP_AGE, GROUP_SALARY, INSIGHT",
                  "value": "numeric value if needed, else null",
                  "insight": "a short human-readable answer or summary"
                }
                Examples:
                - "show all employees" → action: GET_ALL
                - "employees with salary above 50000" → action: FILTER_SALARY, value: 50000
                - "average salary" → action: AVG_SALARY
                - "how many employees" → action: COUNT
                - "total salary" → action: TOTAL_SALARY
                """;

        Map<String, Object> requestBody = Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(
                        Map.of("role", "system", "content", systemPrompt),
                        Map.of("role", "user", "content", userQuestion)
                ),
                "temperature", 0.2
        );

        Map response = webClient.post()
                .uri("/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List<Map> choices = (List<Map>) response.get("choices");
        Map message = (Map) choices.get(0).get("message");
        return (String) message.get("content");
    }
}
