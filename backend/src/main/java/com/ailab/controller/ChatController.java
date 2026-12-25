package com.ailab.controller;

import com.ailab.dto.ChatRequest;
import com.ailab.dto.ChatResponse;
import com.ailab.service.DeepseekService;
import com.ailab.service.StorageService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private DeepseekService deepseekService;

    @Autowired
    private StorageService storageService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            log.info("Received chat request: conversationId={}", request.getConversationId());

            // 获取对话历史
            List<JsonNode> history = storageService.getConversationHistory(request.getConversationId());

            // 添加用户消息
            ObjectNode userMsg = objectMapper.createObjectNode();
            userMsg.put("role", "user");
            userMsg.put("content", request.getMessage());
            history.add(userMsg);

            // 调用 Deepseek API
            String reply = deepseekService.chat(history);

            // 保存消息
            ObjectNode assistantMsg = objectMapper.createObjectNode();
            assistantMsg.put("role", "assistant");
            assistantMsg.put("content", reply);

            storageService.addMessage(request.getConversationId(), userMsg);
            storageService.addMessage(request.getConversationId(), assistantMsg);

            return ResponseEntity.ok(new ChatResponse(reply, request.getConversationId()));

        } catch (Exception e) {
            log.error("Chat error", e);
            return ResponseEntity.internalServerError()
                    .body(ChatResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
