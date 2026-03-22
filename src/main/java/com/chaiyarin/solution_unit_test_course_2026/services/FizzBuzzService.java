package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class FizzBuzzService {

    public String fizzBuzz(int n) {
        if (n < 1 || n > 100) {
            throw new IllegalArgumentException("Number must be between 1 and 100");
        }

        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        }
        if (n % 3 == 0) {
            return "Fizz";
        }
        if (n % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(n);
    }
}
