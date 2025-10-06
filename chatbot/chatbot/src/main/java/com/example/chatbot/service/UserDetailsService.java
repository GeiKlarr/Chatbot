package com.example.chatbot.service;

import com.example.chatbot.model.User;
import com.example.chatbot.model.UserDetails;
import com.example.chatbot.repository.UserDetailsRepository;
import com.example.chatbot.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Optional;

@Service
public class UserDetailsService {

    @Autowired
    private UserDetailsRepository userDetailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;


    public UserDetailsService(UserDetailsRepository userDetailsRepository, ObjectMapper objectMapper) {
        this.userDetailsRepository = userDetailsRepository;
        this.objectMapper = objectMapper;
    }

    public JsonNode editUserDetails(JsonNode body) throws IOException {
        ObjectNode node = objectMapper.createObjectNode();

        Long id = body.get("id").asLong();

        System.err.println(id);
        Optional<UserDetails> optional = userDetailsRepository.findByUserId(id);

        if (optional.isPresent()) {
            UserDetails userDetails = optional.get();

            // Update only if present in request
            if (body.has("firstName")) userDetails.setFirstName(body.get("firstName").asText());
            if (body.has("middleName")) userDetails.setMiddleName(body.get("middleName").asText());
            if (body.has("lastName")) userDetails.setLastName(body.get("lastName").asText());
            if (body.has("studentId")) userDetails.setStudentId(body.get("studentId").asText());
            if (body.has("teacherId")) userDetails.setTeacherId(body.get("teacherId").asText());
            if (body.has("yearLevel")) userDetails.setYearLevel(body.get("yearLevel").asText());
            if (body.has("course")) userDetails.setCourse(body.get("course").asText());
            if (body.has("section")) userDetails.setSection(body.get("section").asText());
            if (body.has("age")) userDetails.setAge(body.get("age").asInt());

            userDetailsRepository.save(userDetails);

            node.put("status", "OK");
            node.put("message", "UserDetails updated successfully");
            node.put("id", userDetails.getId());
            node.put("firstName", userDetails.getFirstName());
            node.put("lastName", userDetails.getLastName());
        } else {
            node.put("status", "FAILED");
            node.put("message", "UserDetails not found");
        }

        return node;
    }
    public ObjectNode getUserDetailsById(Long userId) {
        ObjectNode node = objectMapper.createObjectNode();
        try {
            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isEmpty()) {
                node.put("status", "FAILED");
                node.put("message", "User not found");
                return node;
            }

            System.err.println(userId);

            Optional<UserDetails> detailsOpt = userDetailsRepository.findByUserId(userId);
            if (detailsOpt.isPresent()) {
                User user = userOpt.get();
                UserDetails details = detailsOpt.get();

                node.put("status", "OK");
                node.put("id", user.getId());
                node.put("username", user.getUsername());
                node.put("email", user.getEmail());

                // ✅ UserDetails fields
                node.put("firstName", details.getFirstName());
                node.put("middleName", details.getMiddleName());
                node.put("lastName", details.getLastName());
                node.put("studentId", details.getStudentId());
                node.put("teacherId", details.getTeacherId());
                node.put("yearLevel", details.getYearLevel());
                node.put("course", details.getCourse());
                node.put("section", details.getSection());
                node.put("age", details.getAge());
                node.put("createdAt", details.getCreatedAt().toString());

            } else {
                node.put("status", "OK");
                node.put("message", "No details found for this user");
            }
        } catch (Exception e) {
            e.printStackTrace();
            node.put("status", "FAILED");
            node.put("message", "⚠️ Failed to load user details");
        }
        return node;
    }
}
