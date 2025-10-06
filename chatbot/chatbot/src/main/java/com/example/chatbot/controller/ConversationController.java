package com.example.chatbot.controller;

import com.example.chatbot.dto.ConversationDTO;
import com.example.chatbot.dto.MessageDTO;
import com.example.chatbot.model.Conversation;
import com.example.chatbot.model.Message;
import com.example.chatbot.repository.ConversationRepository;
import com.example.chatbot.repository.MessageRepository;
import com.example.chatbot.service.ConversationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    @Autowired
    private ConversationService conversationService;

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping(value = "/{userId}", produces = "application/json")
    public ResponseEntity<List<ConversationDTO>> getConversations(@PathVariable Long userId) {
        List<ConversationDTO> conversations = conversationService.getUserConversations(userId);
        return ResponseEntity.ok(conversations);
    }

    @PostMapping(value = "/start/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ConversationDTO> startConversation(@PathVariable Long userId) {
        ConversationDTO conversation = conversationService.startConversation(userId);
        return ResponseEntity.ok(conversation);
    }

    @PostMapping(value = "/generate/{conversationId}", produces = "application/json")
    public ResponseEntity<MessageDTO> generate(
            @PathVariable Long conversationId,
            @RequestBody Map<String, String> payload) {

        String userMessage = payload.get("message");

        // save user message
        Message m1 = new Message();
        m1.setSender("You");
//        m1.setMessage(userMessage);
        m1.setConversation(conversationRepository.findById(conversationId).orElseThrow());
        messageRepository.save(m1);

        // AI response (replace with actual AI logic)
        String aiReply = "AI response to: " + userMessage;

        // save AI message
        Message m2 = new Message();
        m2.setSender("AI");
//        m2.setMessage(aiReply);
        m2.setConversation(m1.getConversation());
        messageRepository.save(m2);

        return ResponseEntity.ok(new MessageDTO("AI", aiReply));
    }


    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ConversationDTO>> getAllConversations() {
        return ResponseEntity.ok(conversationService.getAllConversations());
    }


}
