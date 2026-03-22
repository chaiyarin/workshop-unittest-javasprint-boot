package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestDateUtilityService {

    private final DateUtilityService service = new DateUtilityService();

    @Test
    @DisplayName("isWeekend_weekday_returnsFalse")
    void isWeekend_weekday_returnsFalse() {
        // Arrange
        LocalDate weekday = LocalDate.of(2025, 3, 24); // Monday

        // Act
        boolean isWeekend = service.isWeekend(weekday);

        // Assert
        assertFalse(isWeekend);
    }

    @Test
    @DisplayName("isWeekend_saturday_returnsTrue")
    void isWeekend_saturday_returnsTrue() {
        // Arrange
        LocalDate saturday = LocalDate.of(2025, 3, 29); // Saturday

        // Act
        boolean isWeekend = service.isWeekend(saturday);

        // Assert
        assertTrue(isWeekend);
    }

    @Test
    @DisplayName("isWeekend_nullDate_throwsIllegalArgumentException")
    void isWeekend_nullDate_throwsIllegalArgumentException() {
        // Arrange
        LocalDate date = null;

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> service.isWeekend(date));
    }
}
