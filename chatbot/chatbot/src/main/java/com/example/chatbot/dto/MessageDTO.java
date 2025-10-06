package com.example.chatbot.dto;

// MessageDTO.java
public class MessageDTO {
    private String sender;
    private String text;

    public MessageDTO(String sender, String text) {
        this.sender = sender;
        this.text = text;
    }

    // getters & setters

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
