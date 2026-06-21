package com.quickserve.auth.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    @Test
    void testGetSet() {
        LoginRequest req = new LoginRequest();
        req.setEmail("a@gmail.com");
        req.setPassword("123");

        assertEquals("a@gmail.com", req.getEmail());
        assertEquals("123", req.getPassword());
    }
}