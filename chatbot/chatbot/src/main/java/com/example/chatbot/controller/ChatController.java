package com.example.chatbot.controller;

import com.example.chatbot.service.ChatService;
import com.example.chatbot.service.LocalGPTService;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private LocalGPTService localGPTService;
    @Autowired
    private HttpServletRequest httpServletRequest;

    @PostMapping("/chat")
    public Object chat(@RequestBody JsonNode jsonNode, HttpServletRequest request) {
        return chatService.processChat(request, jsonNode);
    }

    @PostMapping("/chatai")
    public Object chatai(@RequestBody JsonNode jsonNode) {
        return localGPTService.processChat(jsonNode);
    }


}
