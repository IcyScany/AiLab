package com.ailab.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Slf4j
@Service
public class DeepseekService {

    @Value("${deepseek.api.key}")
    private String apiKey;

    @Value("${deepseek.api.base-url}")
    private String apiBaseUrl;

    @Value("${deepseek.api.model}")
    private String model;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public String chat(List<JsonNode> messages) throws Exception {
        String url = apiBaseUrl + "/chat/completions";

        // 构建请求体
        ObjectNode requestBody = objectMapper.createObjectNode();
        requestBody.put("model", model);
        requestBody.put("temperature", 0.7);
        requestBody.put("top_p", 0.95);
        requestBody.put("max_tokens", 2000);
        requestBody.put("stream", false);

        ArrayNode messagesArray = objectMapper.createArrayNode();
        for (JsonNode msg : messages) {
            messagesArray.add(msg);
        }
        requestBody.set("messages", messagesArray);

        log.debug("Sending request to Deepseek API: {}", requestBody);

        // 发送请求
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody.toString()))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            log.error("Deepseek API error: {}", response.body());
            throw new RuntimeException("Deepseek API error: " + response.statusCode());
        }

        // 解析响应
        JsonNode responseBody = objectMapper.readTree(response.body());
        String reply = responseBody
                .path("choices")
                .get(0)
                .path("message")
                .path("content")
                .asText();

        log.debug("Deepseek reply: {}", reply);
        return reply;
    }
}
