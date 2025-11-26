package com.example.GlobalMutantesFerrero.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DnaHashCalculationExceptionTest {

    @Test
    void testExceptionMessage() {
        com.example.GlobalMutantesFerrero.exception.DnaHashCalculationException ex = new com.example.GlobalMutantesFerrero.exception.DnaHashCalculationException("Error hashing DNA");
        assertEquals("Error hashing DNA", ex.getMessage());
    }
}
