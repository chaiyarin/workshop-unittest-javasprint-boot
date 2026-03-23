package com.chaiyarin.solution_unit_test_course_2026.repositories;

import com.chaiyarin.solution_unit_test_course_2026.models.CustomerProfile;

import java.util.Optional;

public interface ICustomerProfileRepository {
    Optional<CustomerProfile> findByCustomerId(String customerId);
    boolean existsByCustomerId(String customerId);
}
