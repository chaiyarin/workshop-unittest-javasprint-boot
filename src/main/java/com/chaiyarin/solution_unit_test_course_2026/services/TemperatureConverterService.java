package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class TemperatureConverterService {
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
