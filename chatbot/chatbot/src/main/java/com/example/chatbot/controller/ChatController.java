package com.example.chatbot.controller;

import com.example.chatbot.dto.ChatRequestDTO;
import com.example.chatbot.dto.ChatResponseDTO;
import com.example.chatbot.model.Message;
import com.example.chatbot.repository.MessageRepository;
import com.example.chatbot.service.ChatService;
import com.example.chatbot.service.LocalGPTService;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private LocalGPTService localGPTService;
    @Autowired
    private HttpServletRequest httpServletRequest;

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping("/chat")
    public Object chat(@RequestBody JsonNode jsonNode, HttpServletRequest request) {
        return chatService.processChat(request, jsonNode);
    }

    @PostMapping("/chatai")
    public Object chatai(@RequestBody JsonNode jsonNode) {
        return localGPTService.processChat(jsonNode);
    }

    @PostMapping(value = "/{conversationId}/send", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ChatResponseDTO> sendMessage(
            @PathVariable Long conversationId,
            @RequestBody ChatRequestDTO chatRequest) {

        ChatResponseDTO response = chatService.saveMessageAndBotResponse(conversationId, chatRequest);
        return ResponseEntity.ok(response);
    }


    @GetMapping(value = "/{conversationId}/messages", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Message>> getMessages(@PathVariable Long conversationId) {
        return ResponseEntity.ok(messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId));
    }


}
