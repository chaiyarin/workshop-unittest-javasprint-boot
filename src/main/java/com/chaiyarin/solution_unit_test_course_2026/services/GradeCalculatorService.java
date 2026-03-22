package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class GradeCalculatorService {
    public String calculateGrade(int score) {
        // if (score < 0 || score > 100) throw new IllegalArgumentException();
        if (score >= 80) return "A";
        if (score >= 70) return "B";
        if (score >= 60) return "C";
        if (score >= 50) return "D";
        return "F";
    }
}
