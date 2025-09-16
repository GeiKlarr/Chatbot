package com.example.chatbot.controller;

import com.example.chatbot.service.UserDetailsService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/user/details")
public class UserDetailsController {

    @Autowired
    private UserDetailsService userDetailsService;

    @GetMapping("/{userId}")
    public Object getUserDetails(@PathVariable Long userId) {
        return userDetailsService.getUserDetailsById(userId);
    }

    @PutMapping("/edit")
    public JsonNode editUserDetails(@RequestBody JsonNode body) throws IOException {
        System.err.println(body);
        return userDetailsService.editUserDetails(body);
    }

}
