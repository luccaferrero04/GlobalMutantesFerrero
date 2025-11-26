package com.example.GlobalMutantesFerrero.service;

import com.example.GlobalMutantesFerrero.dto.StatsResponse;
import com.example.GlobalMutantesFerrero.repository.DnaRecordRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para StatsService.
 *
 * OBJETIVO: 6 tests, >95% cobertura
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("StatsService - Tests Unitarios")
class StatsServiceTest {

    @Mock
    private DnaRecordRepository repository;

    @InjectMocks
    private com.example.GlobalMutantesFerrero.service.StatsService statsService;

    @Test
    @DisplayName("Debe calcular estadísticas correctamente con mutantes y humanos")
    void testGetStats_WithMutantsAndHumans() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(40L);
        when(repository.countByIsMutant(false)).thenReturn(100L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(40, stats.getCountMutantDna());
        assertEquals(100, stats.getCountHumanDna());
        assertEquals(0.4, stats.getRatio(), 0.001);
        verify(repository, times(1)).countByIsMutant(true);
        verify(repository, times(1)).countByIsMutant(false);
    }

    @Test
    @DisplayName("Debe calcular ratio = 1.0 cuando hay igual cantidad")
    void testGetStats_EqualCounts() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(50L);
        when(repository.countByIsMutant(false)).thenReturn(50L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(1.0, stats.getRatio(), 0.001);
    }

    @Test
    @DisplayName("Debe retornar ratio = 0 cuando no hay registros")
    void testGetStats_NoRecords() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(0L);
        when(repository.countByIsMutant(false)).thenReturn(0L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(0, stats.getCountMutantDna());
        assertEquals(0, stats.getCountHumanDna());
        assertEquals(0.0, stats.getRatio());
    }

    @Test
    @DisplayName("Debe manejar caso especial: solo mutantes, sin humanos")
    void testGetStats_OnlyMutants() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(40L);
        when(repository.countByIsMutant(false)).thenReturn(0L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(40, stats.getCountMutantDna());
        assertEquals(0, stats.getCountHumanDna());
        assertEquals(40.0, stats.getRatio());  // Caso especial
    }

    @Test
    @DisplayName("Debe manejar caso especial: solo humanos, sin mutantes")
    void testGetStats_OnlyHumans() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(0L);
        when(repository.countByIsMutant(false)).thenReturn(100L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(0, stats.getCountMutantDna());
        assertEquals(100, stats.getCountHumanDna());
        assertEquals(0.0, stats.getRatio());
    }

    @Test
    @DisplayName("Debe calcular ratio > 1 cuando hay más mutantes que humanos")
    void testGetStats_MoreMutantsThanHumans() {
        // Arrange
        when(repository.countByIsMutant(true)).thenReturn(100L);
        when(repository.countByIsMutant(false)).thenReturn(50L);

        // Act
        StatsResponse stats = statsService.getStats();

        // Assert
        assertEquals(100, stats.getCountMutantDna());
        assertEquals(50, stats.getCountHumanDna());
        assertEquals(2.0, stats.getRatio(), 0.001);
    }
}
