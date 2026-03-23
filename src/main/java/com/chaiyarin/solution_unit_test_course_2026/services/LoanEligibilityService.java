package com.chaiyarin.solution_unit_test_course_2026.services;

import com.chaiyarin.solution_unit_test_course_2026.models.CustomerProfile;
import com.chaiyarin.solution_unit_test_course_2026.repositories.ICustomerProfileRepository;

public class LoanEligibilityService {

    private final ICustomerProfileRepository profileRepository;

    public LoanEligibilityService(ICustomerProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    /**
     * ตรวจสอบว่าลูกค้าสามารถขอสินเชื่อได้หรือไม่
     * @param customerId รหัสลูกค้า
     * @param requestedAmount จำนวนเงินที่ขอสินเชื่อ
     * @return true ถ้าผ่านเกณฑ์, false ถ้าไม่ผ่าน
     * @throws IllegalArgumentException ถ้าลูกค้าไม่พบ หรือจำนวนเงินไม่ถูกต้อง
     */
    public boolean isEligibleForLoan(String customerId, double requestedAmount) {
        if (requestedAmount <= 0) {
            throw new IllegalArgumentException("Requested loan amount must be positive");
        }

        CustomerProfile profile = profileRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerId));

        // เกณฑ์ตัวอย่าง (business rules ง่าย ๆ)
        if (profile.getAge() < 20 || profile.getAge() > 65) {
            return false;
        }
        if (!profile.isHasGoodCreditScore()) {
            return false;
        }
        double debtToIncomeRatio = profile.getExistingDebt() / profile.getMonthlyIncome();
        if (debtToIncomeRatio > 0.5) {
            return false;
        }
        // จำนวนเงินที่ขอไม่เกิน 36 เท่าของรายได้ต่อเดือน
        return requestedAmount <= profile.getMonthlyIncome() * 36;
    }

    /**
     * ตรวจสอบว่ามีลูกค้าคนนี้จริงหรือไม่ (method ง่ายสำหรับ verify)
     */
    public boolean customerExists(String customerId) {
        return profileRepository.existsByCustomerId(customerId);
    }
}
