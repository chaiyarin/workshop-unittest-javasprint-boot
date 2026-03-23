package com.chaiyarin.solution_unit_test_course_2026.repositories;

import com.chaiyarin.solution_unit_test_course_2026.models.CustomerProfile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerProfileRepository implements ICustomerProfileRepository {

    private final List<CustomerProfile> profiles = new ArrayList<>();

    public CustomerProfileRepository() {
        // ข้อมูลจำลอง (hard-coded)
        profiles.add(new CustomerProfile("CUST001", 28, 45000.0, 120000.0, true));
        profiles.add(new CustomerProfile("CUST002", 35, 80000.0, 300000.0, false));
        profiles.add(new CustomerProfile("CUST003", 22, 20000.0, 0.0, true));
    }

    @Override
    public Optional<CustomerProfile> findByCustomerId(String customerId) {
        return profiles.stream()
                .filter(p -> p.getCustomerId().equals(customerId))
                .findFirst();
    }

    @Override
    public boolean existsByCustomerId(String customerId) {
        return findByCustomerId(customerId).isPresent();
    }
}
