package ru.rikardo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class WorkoutServiceTest {

    @Mock
    private WorkoutRepository repository;

    @InjectMocks
    private WorkoutService service;

    @Test
    void shouldReturnTrueWhenWorkoutExists() {
        when(repository.existsByName("Running")).thenReturn(true);

        boolean result = service.isWorkoutAvailable("Running");

        assertTrue(result);
        verify(repository).existsByName("Running");
    }

    @Test
    void shouldReturnFalseWhenWorkoutDoesNotExist() {
        when(repository.existsByName("Swimming")).thenReturn(false);

        boolean result = service.isWorkoutAvailable("Swimming");

        assertFalse(result);
        verify(repository).existsByName("Swimming");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldThrowExceptionWhenNameIsBlank(String name) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.isWorkoutAvailable(name)
        );

        assertEquals("Workout name must not be blank", exception.getMessage());
        verifyNoInteractions(repository);
    }
}