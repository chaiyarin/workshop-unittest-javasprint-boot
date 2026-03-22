package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestAccountService {

    private final AccountService service = new AccountService();

    @Test
    void deposit_validAmount_updatesBalance() {
        // Arrange
        double amount = 1000.0;

        // Act
        service.deposit(amount);
        double balance = service.getBalance();

        // Assert
        assertEquals(1000.0, balance);
    }

    // "Workshop – นักเรียนเขียนเพิ่ม 3 test

    // deposit 0 → throw exception
    // deposit หลายครั้งติดกัน → balance ต้องสะสมถูกต้อง
    // deposit ทศนิยม (เช่น 100.50) → balance ต้องมีทศนิยม"

    @Test
    void deposit_multipleTimes_accumulatesCorrectly() {
        // Arrange
        double firstAmount = 500.0;
        double secondAmount = 250.0;

        // Act
        service.deposit(firstAmount);
        service.deposit(secondAmount);
        double balance = service.getBalance();

        // Assert
        assertEquals(750.0, balance);
    }

    @Test
    void deposit_decimalAmount_keepsDecimalInBalance() {
        // Arrange
        double amount = 100.50;

        // Act
        service.deposit(amount);
        double balance = service.getBalance();

        // Assert
        assertEquals(100.50, balance, 0.0001);
    }

    // @Test
    // void deposit_zeroAmount_throwsIllegalArgumentException() {
    // // Arrange
    // double amount = 0.0;

    // // Act + Assert
    // IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, ()
    // -> service.deposit(amount));
    // assertEquals("Deposit amount must be positive", ex.getMessage());
    // }

    // @Test
    // void deposit_negativeAmount_throwsIllegalArgumentException() {
    // // Arrange
    // double amount = -10.0;

    // // Act + Assert
    // IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, ()
    // -> service.deposit(amount));
    // assertEquals("Deposit amount must be positive", ex.getMessage());
    // }
}
