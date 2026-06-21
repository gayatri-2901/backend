package com.quickserve.auth.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterRequestTest {

    @Test
    void testGetSet() {
        RegisterRequest req = new RegisterRequest();
        req.setEmail("a@gmail.com");
        req.setPassword("123");

        assertEquals("a@gmail.com", req.getEmail());
        assertEquals("123", req.getPassword());
    }
}