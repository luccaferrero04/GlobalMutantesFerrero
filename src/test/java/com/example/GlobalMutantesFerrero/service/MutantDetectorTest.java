package com.example.GlobalMutantesFerrero.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para MutantDetector.
 *
 * Cubre:
 * - Casos mutantes (horizontal, vertical, diagonal)
 * - Casos humanos (0-1 secuencias)
 * - Validaciones (null, empty, non-square, invalid chars)
 * - Edge cases
 *
 * OBJETIVO: 17+ tests, >95% cobertura
 */
@DisplayName("MutantDetector - Tests Unitarios")
class MutantDetectorTest {

    private com.example.GlobalMutantesFerrero.service.MutantDetector mutantDetector;

    @BeforeEach
    void setUp() {
        mutantDetector = new com.example.GlobalMutantesFerrero.service.MutantDetector();
    }

    // ==================== CASOS MUTANTES ====================

    @Test
    @DisplayName("Debe detectar mutante con secuencias horizontal y diagonal")
    void testMutantWithHorizontalAndDiagonalSequences() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",  // Horizontal: CCCC
                "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante con secuencias verticales")
    void testMutantWithVerticalSequences() {
        String[] dna = {
                "ATGCGA",
                "ATGTGC",
                "ATATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante con múltiples secuencias horizontales")
    void testMutantWithMultipleHorizontalSequences() {
        String[] dna = {
                "AAAAGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante con diagonales ascendentes y descendentes")
    void testMutantWithBothDiagonals() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante en matriz grande 10x10")
    void testMutantWithLargeDna() {
        String[] dna = {
                "ATGCGATGCA",
                "CAGTGCATGC",
                "TTATGTATGC",
                "AGAAGGATGC",
                "CCCCTAATGC",
                "TCACTGATGC",
                "ATGCGATGCA",
                "CAGTGCATGC",
                "TTATGTATGC",
                "AGAAGGATGC"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante cuando toda la matriz es igual")
    void testMutantAllSameCharacter() {
        String[] dna = {
                "AAAA",
                "AAAA",
                "AAAA",
                "AAAA"
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe detectar mutante con diagonal en esquina")
    void testMutantDiagonalInCorner() {
        String[] dna = {
                "AAAA",  // Horizontal: AAAA
                "TATG",
                "GTAT",
                "CGTA"   // Diagonal: A(3,0), A(2,1), A(1,2), A(0,3)
        };
        assertTrue(mutantDetector.isMutant(dna));
    }

    // ==================== CASOS HUMANOS ====================

    @Test
    @DisplayName("No debe detectar mutante con solo una secuencia")
    void testNotMutantWithOnlyOneSequence() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATTT",  // Solo 1 secuencia: TTTT
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("No debe detectar mutante sin secuencias")
    void testNotMutantWithNoSequences() {
        String[] dna = {
                "ATGC",
                "CAGT",
                "TTAT",
                "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("No debe detectar mutante en matriz 4x4 sin secuencias")
    void testNotMutantSmallDna() {
        String[] dna = {
                "ATCG",
                "CGAT",
                "TACG",
                "GCTA"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    // ==================== VALIDACIONES ====================

    @Test
    @DisplayName("Debe retornar false para DNA null")
    void testNotMutantWithNullDna() {
        assertFalse(mutantDetector.isMutant(null));
    }

    @Test
    @DisplayName("Debe retornar false para array vacío")
    void testNotMutantWithEmptyDna() {
        String[] dna = {};
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe retornar false para matriz no cuadrada")
    void testNotMutantWithNonSquareDna() {
        String[] dna = {
                "ATGC",
                "CAG",      // Longitud diferente
                "TTAT",
                "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe retornar false para caracteres inválidos")
    void testNotMutantWithInvalidCharacters() {
        String[] dna = {
                "ATXC",  // X no es válido
                "CAGT",
                "TTAT",
                "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe retornar false si alguna fila es null")
    void testNotMutantWithNullRow() {
        String[] dna = {
                "ATGC",
                null,    // Fila null
                "TTAT",
                "AGAC"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    @DisplayName("Debe retornar false para matriz muy pequeña (menor a 4x4)")
    void testNotMutantWithTooSmallDna() {
        String[] dna = {
                "ATG",
                "CAG",
                "TTA"
        };
        assertFalse(mutantDetector.isMutant(dna));
    }

    @Test
    void testNotMutantWithSequenceLongerThanFour() {
        String[] dna = {
                "AAAAAA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };

        // "AAAAAA" contiene:
        // AAAA (0-3)
        // AAAA (1-4)
        // AAAA (2-5)
        // Es mutante según las reglas de Magneto.
        assertTrue(mutantDetector.isMutant(dna));
    }

}