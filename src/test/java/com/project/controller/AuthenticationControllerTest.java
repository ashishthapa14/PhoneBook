package com.project.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.dto.UsersDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.hamcrest.Matchers.isA;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AuthenticationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testRegisterAndLogin_Success() throws Exception {
        // Create a new user
        UsersDTO user = new UsersDTO();
        user.setName("testuser");
        user.setEmail("testuser@example.com");
        user.setPassword("password123");
        user.setRole(com.project.model.Role.USER);

        // Register the user
        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated());

        // Login with the new user
        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(content().string(isA(String.class)));
    }

    @Test
    public void testLogin_BadCredentials() throws Exception {
        // Create and register a user
        UsersDTO user = new UsersDTO();
        user.setName("testuser2");
        user.setEmail("testuser2@example.com");
        user.setPassword("password123");
        user.setRole(com.project.model.Role.USER);

        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated());

        // Attempt to login with the wrong password
        user.setPassword("wrongpassword");
        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void testLogin_UserNotFound() throws Exception {
        // Attempt to login with a non-existent user
        UsersDTO user = new UsersDTO();
        user.setName("nonexistent");
        user.setEmail("nonexistent@example.com");
        user.setPassword("password123");

        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isUnauthorized());
    }
}
