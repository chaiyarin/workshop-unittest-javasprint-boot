package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestCustomerService {

    private final CustomerService service = new CustomerService();

    @Test
    void normalizeFullName_mixedCaseName_returnsTitleCase() {
        // Arrange
        String fullName = "chaiYARin   nIamSUwan";
        String expected = "Chaiyarin Niamsuwan";

        // Act
        String result = service.normalizeFullName(fullName);

        // Assert
        assertEquals(expected, result);
    }

    // Workshop – นักเรียนเขียนเพิ่ม 3 test

    // ชื่อที่มีหลายช่องว่างติดกัน → ต้องเหลือแค่ช่องว่างเดียว
    // ชื่อตัวพิมพ์เล็กทั้งหมด → ต้องกลายเป็น Title Case
    // ชื่อที่มีตัวอักษรพิเศษ (เช่น "chai-ya-rin") → ยังคงเก็บ - ไว้
    @Test
    void normalizeFullName_multipleSpaces_returnsSingleSpaces() {
        // Arrange
        String fullName = "  chaiyarin     niamsuwan   ";
        String expected = "Chaiyarin Niamsuwan";

        // Act
        String result = service.normalizeFullName(fullName);

        // Assert
        assertEquals(expected, result);
    }

    @Test
    void normalizeFullName_lowercaseName_returnsTitleCase() {
        // Arrange
        String fullName = "chaiyarin niamsuwan";
        String expected = "Chaiyarin Niamsuwan";

        // Act
        String result = service.normalizeFullName(fullName);

        // Assert
        assertEquals(expected, result);
    }

    @Test
    void normalizeFullName_specialCharacterName_keepsHyphen() {
        // Arrange
        String fullName = "chai-ya-rin";
        String expected = "Chai-ya-rin";

        // Act
        String result = service.normalizeFullName(fullName);

        // Assert
        assertEquals(expected, result);
    }

    @Test
    void normalizeFullName_blankName_throwsIllegalArgumentException() {
        // Arrange
        String fullName = "   ";

        // Act
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> service.normalizeFullName(fullName)
        );

        // Assert
        assertEquals("Full name cannot be empty", ex.getMessage());
    }
}
