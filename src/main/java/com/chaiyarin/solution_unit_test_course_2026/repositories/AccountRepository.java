package com.chaiyarin.solution_unit_test_course_2026.repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.chaiyarin.solution_unit_test_course_2026.models.Account;

public class AccountRepository implements IAccountRepository {

    private final List<Account> accounts = new ArrayList<>();

    public AccountRepository() {
        // Hard-coded sample data to simulate a database.
        accounts.add(new Account("ACC001", 5000.0, "Chaiyarin"));
        accounts.add(new Account("ACC002", 12000.0, "Noppadol"));
        accounts.add(new Account("ACC003", 800.0, "Somchai"));
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return accounts.stream()
                .filter(acc -> acc.getAccountNumber().equals(accountNumber))
                .findFirst();
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return findByAccountNumber(accountNumber).isPresent();
    }

    @Override
    public void updateBalance(String accountNumber, double newBalance) {
        findByAccountNumber(accountNumber).ifPresent(acc -> acc.setBalance(newBalance));
    }

    @Override
    public String getBankName() {
        return "TISCO Bank"; // Constant value, not part of core business logic.
    }
}
