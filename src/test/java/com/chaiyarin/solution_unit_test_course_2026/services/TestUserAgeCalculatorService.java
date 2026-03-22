package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TestUserAgeCalculatorService {

    private final UserAgeCalculatorService service = new UserAgeCalculatorService();

    @Test
    void calculateAge_birthDateIsToday_returnsZero() {
        // Arrange
        LocalDate birthDate = LocalDate.now();

        // Act
        int age = service.calculateAge(birthDate);

        // Assert
        assertEquals(0, age);
    }

    @Test
    void calculateAge_exactlyTwentyYearsAgo_returnsTwenty() {
        // Arrange
        LocalDate birthDate = LocalDate.now().minusYears(20);

        // Act
        int age = service.calculateAge(birthDate);

        // Assert
        assertEquals(20, age);
    }

    @Test
    void calculateAge_birthdayIsTomorrow_returnsNineteen() {
        // Arrange
        LocalDate birthDate = LocalDate.now().minusYears(20).plusDays(1);

        // Act
        int age = service.calculateAge(birthDate);

        // Assert
        assertEquals(19, age);
    }

    @Disabled("Pending business rule: future birthDate should throw IllegalArgumentException")
    @Test
    void calculateAge_futureBirthDate_shouldFailUntilValidationIsAdded() {
        // Arrange
        LocalDate birthDate = LocalDate.now().plusDays(1);

        // Act
        int age = service.calculateAge(birthDate);

        // Assert (intentionally failing while this case is disabled)
        assertEquals(0, age);
    }
}
