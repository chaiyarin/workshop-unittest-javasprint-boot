package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TestTransferService {

    private final TransferService service = new TransferService();

    @Disabled
    @Test
    void validateTransfer_positiveAmount_doesNotThrowException() {
        // Arrange
        double amount = 200.0;

        // Act + Assert
        assertDoesNotThrow(() -> service.validateTransfer(amount));
    }

    @Disabled
    @Test
    void validateTransfer_zeroAmount_throwsIllegalArgumentException() {
    }

    @Disabled
    @Test
    void validateTransfer_negativeAmount_throwsIllegalArgumentException() {
    }
}
