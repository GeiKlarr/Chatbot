package com.example.chatbot.controller;

import com.example.chatbot.model.User;
import com.example.chatbot.model.UserDetails;
import com.example.chatbot.repository.UserDetailsRepository;
import com.example.chatbot.repository.UserRepository;
import com.example.chatbot.security.JwtUtil;
import com.example.chatbot.service.BaseService;
import com.example.chatbot.service.UserService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController extends BaseService {

    private final JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    UserDetailsRepository userDetailsRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    public AuthController(JwtUtil jwtUtil, UserService userService, UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/login")
    public JsonNode login(@RequestBody JsonNode login) throws IOException {
        ObjectNode node = getObjectMapper().createObjectNode();

        String username = login.get("username").asText();
        String password = login.get("password").asText();

        return userService.findByUsername(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword())) // ✅ hashed check
                .map(user -> {
                    String token = jwtUtil.generateToken(username);

                    node.put("status", "OK");
                    node.put("token", token);
                    node.put("username", username);
                    node.put("id", user.getId());
                    node.put("role", user.getRole());


                    return node;
                })
                .orElseGet(() -> {
                    node.put("status", "FAILED");
                    node.put("message", "Invalid username or password");
                    return node;
                });
    }

    // ✅ Token validation endpoint
    @PostMapping("/validate")
    public Object validate(@RequestBody JsonNode jsonNode) {
        String token = jsonNode.get("token").asText();

        if (jwtUtil.validateToken(token)) {
            String username = jwtUtil.extractUsername(token);
            return ResponseEntity.ok("Token is valid for user: " + username);
        } else {
            return ResponseEntity.status(401).body("Invalid or expired token");
        }
    }

    // ✅ Signup endpoint
    @PostMapping("/signup")
    public ResponseEntity<Object> signup(@RequestBody JsonNode jsonNode) throws IOException {
        String username = jsonNode.get("username").asText();
        String email = jsonNode.get("email").asText();
        String password = jsonNode.get("password").asText();

        // ✅ Check if user already exists
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return ResponseEntity.status(400).body("Email already registered");
        }

        // ✅ Hash the password
        String encodedPassword = passwordEncoder.encode(password);


        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(encodedPassword);
        newUser.setRole("STUDENT");

        userRepository.save(newUser);

        // ✅ Create UserDetails (empty/default values for now)
        UserDetails userDetails = new UserDetails();
        userDetails.setUser(newUser);

        userDetailsRepository.save(userDetails);

        // ✅ Generate JWT
        String token = jwtUtil.generateToken(username);

        ObjectNode response = new ObjectMapper().createObjectNode();
        response.put("username", username);
        response.put("email", email);
        response.put("role", newUser.getRole());
        response.put("token", token);

        return ResponseEntity.ok(response);
    }


}
