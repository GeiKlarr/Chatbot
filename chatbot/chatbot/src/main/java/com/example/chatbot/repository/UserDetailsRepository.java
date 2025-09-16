package com.example.chatbot.repository;

import com.example.chatbot.model.User;
import com.example.chatbot.model.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {
    Optional<UserDetails> findByUser(User user);
    Optional<UserDetails> findByUserId(Long userId);


}
