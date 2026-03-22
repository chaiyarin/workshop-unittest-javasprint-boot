package com.chaiyarin.solution_unit_test_course_2026.services;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public String normalizeFullName(String fullName) {
        // if (fullName == null || fullName.trim().isEmpty()) {
        //     throw new IllegalArgumentException("Full name cannot be empty");
        // }
        String trimmed = fullName.trim();
        String[] parts = trimmed.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                sb.append(Character.toUpperCase(part.charAt(0)))
                  .append(part.substring(1).toLowerCase())
                  .append(" ");
            }
        }
        return sb.toString().trim();
    }
}
