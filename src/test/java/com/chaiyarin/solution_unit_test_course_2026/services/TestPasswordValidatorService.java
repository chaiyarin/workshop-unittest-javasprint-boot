package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TestPasswordValidatorService {

    private final PasswordValidatorService service = new PasswordValidatorService();

    @Test
    void isStrongPassword_validStrongPassword_returnsTrue() {
        // Arrange
        String password = "StrongPass1!";

        // Act
        boolean result = service.isStrongPassword(password);

        // Assert
        assertTrue(result);
    }

    // Task นักเรียน (ใช้ setup เดียวกัน เขียนเพิ่ม 2–3 test)
    // password สั้นเกิน 8 ตัว
    // ไม่มีตัวพิมพ์ใหญ่
    // มีตัวเลขแต่ไม่มี special char"

    @Test
    void isStrongPassword_passwordTooShort_returnsFalse() {
        // Arrange
        String password = "Ab1!xyz";

        // Act
        boolean result = service.isStrongPassword(password);

        // Assert
        assertFalse(result);
    }

    @Test
    void isStrongPassword_noUppercase_returnsFalse() {
        // Arrange
        String password = "strongpass1!";

        // Act
        boolean result = service.isStrongPassword(password);

        // Assert
        assertFalse(result);
    }

    @Test
    void isStrongPassword_hasNumberButNoSpecialChar_returnsFalse() {
        // Arrange
        String password = "Strongpass1";

        // Act
        boolean result = service.isStrongPassword(password);

        // Assert
        assertFalse(result);
    }
}
