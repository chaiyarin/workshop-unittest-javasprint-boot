package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class TransferService {

    public void validateTransfer(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
    }
}
