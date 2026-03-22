package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTransactionService {

    private TransactionService service = new TransactionService();

    @BeforeEach
    void setup() {
        service = new TransactionService();
        service.addTransaction(1000.0);
        service.addTransaction(-500.0);
        service.addTransaction(200.0);
    }

    @Test
    void getRecentTransactions_limitLessThanSize_returnsLastN() {
        // Arrange
        int limit = 2;

        // Act
        List<Double> recent = service.getRecentTransactions(limit);

        // Assert
        assertEquals(List.of(-500.0, 200.0), recent);
    }

    @Test
    void getRecentTransactions_limitGreaterThanSize_returnsAll() {
        // Arrange
        int limit = 5;

        // Act
        List<Double> recent = service.getRecentTransactions(limit);

        // Assert
        assertEquals(3, recent.size());
        assertEquals(List.of(1000.0, -500.0, 200.0), recent);
    }

    // Workshop – นักเรียนเขียนเพิ่ม 3 test

    // limit = 1 → ต้อง return transaction ล่าสุดตัวเดียว
    // limit = 0 → throw IllegalArgumentException
    // ยังไม่มี transaction เลย → return empty list

    @Test
    void getRecentTransactions_limitOne_returnsLatestTransactionOnly() {
        // Arrange
        int limit = 1;

        // Act
        List<Double> recent = service.getRecentTransactions(limit);

        // Assert
        assertEquals(List.of(200.0), recent);
    }

    // @Test
    // void getRecentTransactions_limitZero_throwsIllegalArgumentException() {
    //     // Arrange
    //     int limit = 0;

    //     // Act + Assert
    //     assertThrows(IllegalArgumentException.class, () -> service.getRecentTransactions(limit));
    // }

    @Test
    void getRecentTransactions_noTransactions_returnsEmptyList() {
        // Arrange
        TransactionService emptyService = new TransactionService();
        int limit = 3;

        // Act
        List<Double> recent = emptyService.getRecentTransactions(limit);

        // Assert
        assertEquals(List.of(), recent);
    }
}
