package com.chaiyarin.solution_unit_test_course_2026.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final List<Double> transactionAmounts = new ArrayList<>();

    public void addTransaction(double amount) {
        transactionAmounts.add(amount);
    }

    public List<Double> getRecentTransactions(int limit) {
        // if (limit <= 0) {
        //     throw new IllegalArgumentException("Limit must be positive");
        // }
        int start = Math.max(0, transactionAmounts.size() - limit);
        return transactionAmounts.subList(start, transactionAmounts.size());
    }
}
