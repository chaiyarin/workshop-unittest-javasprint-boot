package com.chaiyarin.solution_unit_test_course_2026.services;

import com.chaiyarin.solution_unit_test_course_2026.models.Account;
import com.chaiyarin.solution_unit_test_course_2026.repositories.IAccountRepository;

public class AccountService {

    private final IAccountRepository repository;

    public AccountService(IAccountRepository repository) {
        this.repository = repository;
    }

    /**
     * ตรวจสอบยอดเงินคงเหลือ
     */
    public double checkBalance(String accountNumber) {
        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountNumber));
        return account.getBalance();
    }

    /**
     * ตรวจสอบว่าบัญชีมีอยู่จริงหรือไม่ (ใช้ใน transfer หรือ validation)
     */
    public boolean accountExists(String accountNumber) {
        return repository.existsByAccountNumber(accountNumber);
    }

    /**
     * ตัวอย่าง method ที่ไม่ใช้ repository เลย (เพื่อแสดง Dummy)
     */
    public String getBankInfo() {
        // เรียก method ที่ไม่เกี่ยวกับ business logic หลัก
        return "Bank: " + repository.getBankName() + " - Version 1.0";
    }
}
