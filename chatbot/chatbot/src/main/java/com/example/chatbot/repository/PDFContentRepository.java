package com.example.chatbot.repository;

import com.example.chatbot.model.PDFContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PDFContentRepository extends JpaRepository<PDFContent, Long> {
    Optional<PDFContent> findTopByOrderByCreatedAtDesc();
    List<PDFContent> findAllByOrderByCreatedAtDesc();
}
