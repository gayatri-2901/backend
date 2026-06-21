package com.quickserve.auth.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserFields() {
        User user = new User();
        user.setEmail("test@gmail.com");
        user.setPassword("123");

        assertEquals("test@gmail.com", user.getEmail());
        assertEquals("123", user.getPassword());
    }
}