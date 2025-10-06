package com.example.chatbot.repository;

import com.example.chatbot.model.Conversation;
import com.example.chatbot.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversationId(Long conversationId);
    List<Message> findByConversationIdOrderByCreatedAtAsc(Long conversationId);
}