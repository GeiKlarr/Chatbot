package com.example.chatbot.dto;

import com.example.chatbot.model.Message;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

// ConversationDTO.java
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConversationDTO {
    private Long conversationId;
    private LocalDateTime createdAt;
    private List<Message> messages;

    public ConversationDTO(Long conversationId, LocalDateTime createdAt, List<Message> messages) {
        this.conversationId = conversationId;
        this.createdAt = createdAt;
        this.messages = messages;
    }

    // getters & setters

    public Long getConversationId() {
        return conversationId;
    }

    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}
