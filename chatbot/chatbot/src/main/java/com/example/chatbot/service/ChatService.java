package com.example.chatbot.service;

import ph.com.halcyonmarine.util.HttpUtil;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ChatService extends BaseService{

    @Autowired
    private HttpUtil httpUtil;

    public Object processChat(HttpServletRequest request, JsonNode jsonNode) {
        String message = jsonNode.has("message") ? jsonNode.get("message").asText() : "No message received";

        try {
            // Prepare request body for OpenAI
            Map<String, Object> payload = new HashMap<>();
            payload.put("model", "gpt-3.5-turbo"); // or gpt-4 if available
            payload.put("messages", new Object[]{
                    Map.of("role", "user", "content", message)
            });

            // Call OpenAI API
            ResponseEntity<JsonNode> response = httpUtil.httpRequest(
                    "https://api.openai.com/v1/chat/completions",
                    HttpMethod.POST,
                    payload,
                    getOpenApiKey() // pass as token (optional depending on HttpUtil)
            );

            JsonNode body = response.getBody();
            String reply = "⚠️ No reply from OpenAI";

            if (body != null && body.has("choices")) {
                reply = body.get("choices").get(0).get("message").get("content").asText();
            }

            Map<String, Object> result = new HashMap<>();
            result.put("reply", reply);
            return result;

        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> error = new HashMap<>();
            error.put("reply", "⚠️ Error connecting to OpenAI");
            return error;
        }
    }
}
