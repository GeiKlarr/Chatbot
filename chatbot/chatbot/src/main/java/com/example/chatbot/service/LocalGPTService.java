package com.example.chatbot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
@Service
public class LocalGPTService {

    @Autowired
    private ph.com.halcyonmarine.util.HttpUtil httpUtil;

    public Object processChat(JsonNode jsonNode) {
        try {
            ResponseEntity<JsonNode> response = httpUtil.httpPostRequest(
                    "http://localhost:5005/generate",
                    jsonNode
            );
            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> error = new HashMap<>();
            error.put("reply", "Something went wrong. Please try again later.");
            return error;
        }
    }
}