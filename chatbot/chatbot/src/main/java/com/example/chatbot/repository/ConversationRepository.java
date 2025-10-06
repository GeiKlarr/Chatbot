package com.example.chatbot.repository;

import com.example.chatbot.model.Conversation;
import com.example.chatbot.model.PDFContent;
import com.example.chatbot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    List<Conversation> findByUserId(Long userId);
    List<Conversation> findAllByOrderByCreatedAtDesc();
}