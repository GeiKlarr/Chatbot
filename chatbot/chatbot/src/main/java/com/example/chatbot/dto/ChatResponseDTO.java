package com.example.chatbot.dto;


import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatResponseDTO {
    private Long conversationId;
    private String userMessage;
    private String aiResponse;
    private LocalDateTime createdAt;
}

