package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestMathService {
	private final MathService mathService = new MathService();

	@Test
	void add_shouldReturnSum_whenBothNumbersArePositive() {
		int result = mathService.add(2, 3);

		assertEquals(5, result);
	}

	@Test
	void add_shouldReturnSameNumber_whenAddingZero() {
		int result = mathService.add(7, 0);

		assertEquals(7, result);
	}

	@Test
	void add_shouldReturnCorrectSum_whenUsingNegativeNumber() {
		int result = mathService.add(-4, 10);

		assertEquals(6, result);
	}
}
