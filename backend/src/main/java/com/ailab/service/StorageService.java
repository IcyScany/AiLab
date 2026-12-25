package com.ailab.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class StorageService {

    private final String dataDir = "data";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public StorageService() {
        // 创建数据目录
        new File("data").mkdirs();
    }

    public List<JsonNode> getConversationHistory(String conversationId) {
        try {
            String filePath = dataDir + "/" + conversationId + ".json";
            File file = new File(filePath);

            if (!file.exists()) {
                return new ArrayList<>();
            }

            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return objectMapper.readValue(content, List.class);

        } catch (Exception e) {
            log.error("Error reading conversation history", e);
            return new ArrayList<>();
        }
    }

    public void addMessage(String conversationId, JsonNode message) {
        try {
            List<JsonNode> history = getConversationHistory(conversationId);
            history.add(message);

            String filePath = dataDir + "/" + conversationId + ".json";
            String content = objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(history);
            Files.write(Paths.get(filePath), content.getBytes());

            log.debug("Message saved for conversation: {}", conversationId);

        } catch (Exception e) {
            log.error("Error saving message", e);
        }
    }

    public void deleteConversation(String conversationId) {
        try {
            String filePath = dataDir + "/" + conversationId + ".json";
            Files.deleteIfExists(Paths.get(filePath));
            log.debug("Conversation deleted: {}", conversationId);
        } catch (Exception e) {
            log.error("Error deleting conversation", e);
        }
    }
}
