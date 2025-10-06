package com.example.chatbot.service;

import com.example.chatbot.dto.ConversationDTO;
import com.example.chatbot.dto.MessageDTO;
import com.example.chatbot.model.Conversation;
import com.example.chatbot.repository.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConversationService {
    @Autowired
    private ConversationRepository conversationRepository;

    public List<ConversationDTO> getUserConversations(Long userId) {
        List<Conversation> conversations = conversationRepository.findByUserId(userId);

//        return conversations.stream()
//                .map(c -> new ConversationDTO(
//                        c.getId(),
//                        c.getCreatedAt(),
//                        c.getMessages().stream()
//                                .map(m -> new MessageDTO(m.getSender(), m.getC()))
//                                .collect(Collectors.toList())
//                ))
//                .collect(Collectors.toList());
        return null;
    }



    public ConversationDTO startConversation(Long userId) {
//        Conversation convo = Conversation.builder()
//                .userId(userId)
//                .createdAt(LocalDateTime.now())
//                .build();
//        conversationRepository.save(convo);
//
//        return new ConversationDTO(convo.getId(), convo.getCreatedAt());
        return null;
    }

    public List<ConversationDTO> getAllConversations() {
//        return conversationRepository.findAll()
//                .stream()
//                .map(c -> new ConversationDTO(c.getId(), c.getCreatedAt()))
//                .collect(Collectors.toList());
        return null;
    }

}
