package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestTemperatureConverterService {

    private final TemperatureConverterService service = new TemperatureConverterService();

    @Test
    void celsiusToFahrenheit_zeroCelsius_returns32F() {
        assertEquals(32.0, service.celsiusToFahrenheit(0.0), 0.001);
    }

    // ถ้ากรอก 100°C → จะได้เท่าไหร่ 212°F
    // ถ้ากรอก -40°C → ควรจะได้เท่าไหร่ -40°F (จุดตัด)
    // ถ้ากรอก 37°C (อุณหภูมิร่างกาย)z → ?

    // เฉลย
    @Test
    void celsiusToFahrenheit_boilingPoint_returns212F() {
        assertEquals(212.0, service.celsiusToFahrenheit(100.0), 0.001);
    }

    // เฉลย
    @Test
    void celsiusToFahrenheit_negativeForty_returnsNegativeFortyF() {
        assertEquals(-40.0, service.celsiusToFahrenheit(-40.0));
    }

    // เฉลย
    @Test
    void celsiusToFahrenheit_bodyTemperature_returns98Point6F() {
        assertEquals(98.6, service.celsiusToFahrenheit(37.0), 0.001);
    }
}
