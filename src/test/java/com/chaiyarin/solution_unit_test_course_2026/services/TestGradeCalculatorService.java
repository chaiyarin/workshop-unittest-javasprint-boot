package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestGradeCalculatorService {

    private final GradeCalculatorService service = new GradeCalculatorService();

    // @Test
    // void calculateGrade_scoreLessThanZero_throwsException_case1() {
    //     // Arrange
    //     int score = -1;

    //     // Act & Assert
    //     assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(score));
    // }

    // @Test
    // void calculateGrade_scoreLessThanZero_throwsException_case2() {
    //     // Arrange
    //     int score = -10;

    //     // Act & Assert
    //     assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(score));
    // }

    // @Test
    // void calculateGrade_scoreGreaterThan100_throwsException_case3() {
    //     // Arrange
    //     int score = 101;

    //     // Act & Assert
    //     assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(score));
    // }

    @Test
    void calculateGrade_scoreInARange_returnsA_case1() {
        // Arrange
        int score = 80;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("A", grade);
    }

    @Test
    void calculateGrade_scoreInARange_returnsA_case2() {
        // Arrange
        int score = 90;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("A", grade);
    }

    @Test
    void calculateGrade_scoreInARange_returnsA_case3() {
        // Arrange
        int score = 100;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("A", grade);
    }

    @Test
    void calculateGrade_scoreInBRange_returnsB_case1() {
        // Arrange
        int score = 70;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("B", grade);
    }

    @Test
    void calculateGrade_scoreInBRange_returnsB_case2() {
        // Arrange
        int score = 75;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("B", grade);
    }

    @Test
    void calculateGrade_scoreInBRange_returnsB_case3() {
        // Arrange
        int score = 79;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("B", grade);
    }

    @Test
    void calculateGrade_scoreInCRange_returnsC_case1() {
        // Arrange
        int score = 60;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("C", grade);
    }

    @Test
    void calculateGrade_scoreInCRange_returnsC_case2() {
        // Arrange
        int score = 65;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("C", grade);
    }

    @Test
    void calculateGrade_scoreInCRange_returnsC_case3() {
        // Arrange
        int score = 69;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("C", grade);
    }

    @Test
    void calculateGrade_scoreInDRange_returnsD_case1() {
        // Arrange
        int score = 50;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("D", grade);
    }

    @Test
    void calculateGrade_scoreInDRange_returnsD_case2() {
        // Arrange
        int score = 55;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("D", grade);
    }

    @Test
    void calculateGrade_scoreInDRange_returnsD_case3() {
        // Arrange
        int score = 59;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("D", grade);
    }

    @Test
    void calculateGrade_scoreInFRange_returnsF_case1() {
        // Arrange
        int score = 0;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("F", grade);
    }

    @Test
    void calculateGrade_scoreInFRange_returnsF_case2() {
        // Arrange
        int score = 25;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("F", grade);
    }

    @Test
    void calculateGrade_scoreInFRange_returnsF_case3() {
        // Arrange
        int score = 49;

        // Act
        String grade = service.calculateGrade(score);

        // Assert
        assertEquals("F", grade);
    }
}
