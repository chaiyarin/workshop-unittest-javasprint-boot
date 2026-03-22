package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TestGradeCalculatorService {

    private final GradeCalculatorService service = new GradeCalculatorService();
    // เดี๋ยวไว้มาเปิดอีกบทนึง บท Error Exception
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


    @ParameterizedTest
    @CsvSource({
        "80, A",
        "90, A",
        "100, A",
        "70, B",
        "75, B",
        "79, B",
        "60, C",
        "65, C",
        "69, C",
        "50, D",
        "55, D",
        "59, D",
        "0, F",
        "25, F",
        "49, F"
    })
    void calculateGrade_validScore_returnsExpectedGrade(int score, String expectedGrade) {
        // Arrange

        // Act
        String actualGrade = service.calculateGrade(score);

        // Assert
        assertEquals(expectedGrade, actualGrade);
    }
}
