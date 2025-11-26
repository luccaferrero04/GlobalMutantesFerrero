package com.example.GlobalMutantesFerrero.exception;

import com.example.GlobalMutantesFerrero.dto.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final com.example.GlobalMutantesFerrero.exception.GlobalExceptionHandler handler = new com.example.GlobalMutantesFerrero.exception.GlobalExceptionHandler();

    @Test
    void testHandleInvalidDna() {
        IllegalArgumentException ex = new IllegalArgumentException("DNA inválido");

        ResponseEntity<ErrorResponse> response = handler.handleInvalidDna(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("DNA inválido", response.getBody().getMessage());
    }
}