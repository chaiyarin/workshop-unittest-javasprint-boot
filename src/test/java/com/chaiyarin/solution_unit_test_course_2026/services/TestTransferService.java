package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestTransferService {

    private final TransferService service = new TransferService();

    @Test
    void validateTransfer_positiveAmount_doesNotThrowException() {
        // Arrange
        double amount = 200.0;

        // Act + Assert
        assertDoesNotThrow(() -> service.validateTransfer(amount));
    }

    @Test
    void validateTransfer_zeroAmount_throwsIllegalArgumentException() {
        // Arrange
        double amount = 0.0;

        // Act
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> service.validateTransfer(amount)
        );

        // Assert
        assertEquals("Transfer amount must be positive", ex.getMessage());
    }

    @Test
    void validateTransfer_negativeAmount_throwsIllegalArgumentException() {
        // Arrange
        double amount = -50.0;

        // Act
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> service.validateTransfer(amount)
        );

        // Assert
        assertEquals("Transfer amount must be positive", ex.getMessage());
    }
}
