package com.chaiyarin.solution_unit_test_course_2026.controllers;

import com.chaiyarin.solution_unit_test_course_2026.models.Account;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    // Hard-coded data สำหรับการสอน (simulate response)
    private static final List<Account> MOCK_ACCOUNTS = List.of(
            new Account("ACC001", 5000.0, "Chaiyarin Niamsuwan"),
            new Account("ACC002", 12000.0, "Noppadol Srisuk"),
            new Account("ACC003", 800.0, "Somchai Jaidee")
    );

    /**
     * GET /api/accounts
     * Return all accounts (hard-coded)
     */
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(MOCK_ACCOUNTS);
    }

    /**
     * GET /api/accounts/{accountNumber}
     * Return single account or 404
     */
    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccountByNumber(@PathVariable String accountNumber) {
        return MOCK_ACCOUNTS.stream()
                .filter(acc -> acc.getAccountNumber().equals(accountNumber))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * POST /api/accounts
     * Create new account (hard-coded success)
     */
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account newAccount) {
        if (newAccount.getBalance() < 0) {
            return ResponseEntity.badRequest().body(null); // 400 Bad Request
        }
        // Simulate creation - return the same object with ID-like number
        return ResponseEntity.status(HttpStatus.CREATED).body(newAccount);
    }

    /**
     * PUT /api/accounts/{accountNumber}/deposit
     * Deposit money (hard-coded)
     */
    @PutMapping("/{accountNumber}/deposit")
    public ResponseEntity<Double> deposit(
            @PathVariable String accountNumber,
            @RequestParam double amount) {

        if (amount <= 0) {
            return ResponseEntity.badRequest().body(null); // 400
        }

        // Simulate success - return new balance (hard-coded)
        double newBalance = 5000.0 + amount; // ใช้ค่าเริ่มต้นสมมติ
        return ResponseEntity.ok(newBalance);
    }

    /**
     * DELETE /api/accounts/{accountNumber}
     * Delete account (hard-coded always success for demo)
     */
    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<Void> deleteAccount(@PathVariable String accountNumber) {
        // Simulate success
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
