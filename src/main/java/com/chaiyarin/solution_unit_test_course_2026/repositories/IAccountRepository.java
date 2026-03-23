package com.chaiyarin.solution_unit_test_course_2026.repositories;

import java.util.Optional;

import com.chaiyarin.solution_unit_test_course_2026.models.Account;

public interface IAccountRepository {

    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);

    void updateBalance(String accountNumber, double newBalance);

    // Simple method for Dummy example; not part of main business logic.
    String getBankName();
}
