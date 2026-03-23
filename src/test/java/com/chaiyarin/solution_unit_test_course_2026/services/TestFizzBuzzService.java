package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestFizzBuzzService {

    private final FizzBuzzService service = new FizzBuzzService();

    @Test
    void fizzBuzz_lessThanRange_throwsIllegalArgumentException() {
        // Arrange
        int n = 0;

        // Act
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.fizzBuzz(n));

        // Assert
        assertEquals("Number must be between 1 and 100", ex.getMessage());
    }

    @Test
    void fizzBuzz_greaterThanRange_throwsIllegalArgumentException() {
        // Arrange
        int n = 101;

        // Act
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.fizzBuzz(n));

        // Assert
        assertEquals("Number must be between 1 and 100", ex.getMessage());
    }

    @Test
    void fizzBuzz_divisibleByThreeAndFive_returnsFizzBuzz() {
        // Arrange
        int n = 15;

        // Act
        String result = service.fizzBuzz(n);

        // Assert
        assertEquals("FizzBuzz", result);
    }

    @Test
    void fizzBuzz_divisibleByThreeOnly_returnsFizz() {
        // Arrange
        int n = 9;

        // Act
        String result = service.fizzBuzz(n);

        // Assert
        assertEquals("Fizz", result);
    }

    @Test
    void fizzBuzz_divisibleByFiveOnly_returnsBuzz() {
        // Arrange
        int n = 10;

        // Act
        String result = service.fizzBuzz(n);

        // Assert
        assertEquals("Buzz", result);
    }

    @Test
    void fizzBuzz_notDivisibleByThreeOrFive_returnsNumberAsString() {
        // Arrange
        int n = 7;

        // Act
        String result = service.fizzBuzz(n);

        // Assert
        assertEquals("7", result);
    }
}
