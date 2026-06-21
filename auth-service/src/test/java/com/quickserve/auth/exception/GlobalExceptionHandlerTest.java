package com.quickserve.auth.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void testHandleRuntimeException() {

        RuntimeException ex =
                new RuntimeException("Error");

        ResponseEntity<String> response =
                handler.handleRuntime(ex);

        assertEquals(400, response.getStatusCode().value());
    }
}