package com.quickserve.auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quickserve.auth.dto.LoginRequest;
import com.quickserve.auth.dto.RegisterRequest;
import com.quickserve.auth.service.AuthService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthControllerTest {

    private MockMvc mockMvc;

    private AuthService authService;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {

        authService = mock(AuthService.class);

        AuthController controller =
                new AuthController(authService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        objectMapper = new ObjectMapper();
    }

    @Test
    void testRegister() throws Exception {

        RegisterRequest request = new RegisterRequest();

        request.setName("Gayatri");
        request.setEmail("test@gmail.com");
        request.setPassword("123456");

        when(authService.register(any(RegisterRequest.class)))
                .thenReturn("User registered");

        mockMvc.perform(post("/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void testLogin() throws Exception {

        LoginRequest request = new LoginRequest();

        request.setEmail("test@gmail.com");
        request.setPassword("123456");

        when(authService.login(any(LoginRequest.class)))
                .thenReturn(null);

        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }
}