package com.example.chatbot.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class BaseService {
    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    private HttpServletRequest httpServletRequest;

    @Value("${openai.api.key}")
    private String open_api_key;

    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
    public HttpServletRequest getHttpServletRequest() {
        return httpServletRequest;
    }

    public String getOpenApiKey() {return open_api_key; }
}
