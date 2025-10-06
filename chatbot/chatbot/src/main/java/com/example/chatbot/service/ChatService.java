package com.example.chatbot.service;

import com.example.chatbot.dto.ChatRequestDTO;
import com.example.chatbot.dto.ChatResponseDTO;
import com.example.chatbot.model.Conversation;
import com.example.chatbot.model.Message;
import com.example.chatbot.repository.ConversationRepository;
import com.example.chatbot.repository.MessageRepository;
import ph.com.halcyonmarine.util.HttpUtil;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class ChatService extends BaseService{

    @Autowired
    private HttpUtil httpUtil;

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private MessageRepository messageRepository;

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

    public ChatResponseDTO saveMessageAndBotResponse(Long conversationId, ChatRequestDTO chatRequest) {

//        Conversation conversation = conversationRepository.findById(conversationId)
//                .orElseThrow(() -> new RuntimeException("Conversation not found"));
//
//        // ✅ Save user message
//        Message userMsg = Message.builder()
//                .sender("USER")
//                .content(chatRequest.getMessage())   // works now
//                .createdAt(LocalDateTime.now())
//                .conversation(conversation)
//                .build();
//        messageRepository.save(userMsg);
//
//        // ✅ Call AI service here (dummy for now)
//        String aiReply = "This is AI response.";
//
//        // ✅ Save AI response
//        Message aiMsg = Message.builder()
//                .sender("AI")
//                .content(aiReply)
//                .createdAt(LocalDateTime.now())
//                .conversation(conversation)
//                .build();
//        messageRepository.save(aiMsg);
//
//        // ✅ Return both
//        return ResponseEntity.ok(Map.of(
//                "userMessage", userMsg.getContent(),
//                "aiResponse", aiMsg.getContent(),
//                "createdAt", userMsg.getCreatedAt()
//        ));
        return null;
    }
}
