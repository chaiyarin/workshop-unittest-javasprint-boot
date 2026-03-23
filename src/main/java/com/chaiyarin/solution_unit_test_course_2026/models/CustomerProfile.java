package com.chaiyarin.solution_unit_test_course_2026.models;

public class CustomerProfile {
    private String customerId;
    private int age;
    private double monthlyIncome;
    private double existingDebt;
    private boolean hasGoodCreditScore;

    public CustomerProfile(String customerId, int age, double monthlyIncome, double existingDebt, boolean hasGoodCreditScore) {
        this.customerId = customerId;
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.existingDebt = existingDebt;
        this.hasGoodCreditScore = hasGoodCreditScore;
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(double monthlyIncome) { this.monthlyIncome = monthlyIncome; }

    public double getExistingDebt() { return existingDebt; }
    public void setExistingDebt(double existingDebt) { this.existingDebt = existingDebt; }

    public boolean isHasGoodCreditScore() { return hasGoodCreditScore; }
    public void setHasGoodCreditScore(boolean hasGoodCreditScore) { this.hasGoodCreditScore = hasGoodCreditScore; }
}
