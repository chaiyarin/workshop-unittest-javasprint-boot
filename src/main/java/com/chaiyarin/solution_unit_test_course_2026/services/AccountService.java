package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private double balance = 0.0;

    public void deposit(double amount) {
        // if (amount <= 0) {
        //     throw new IllegalArgumentException("Deposit amount must be positive");
        // }
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
