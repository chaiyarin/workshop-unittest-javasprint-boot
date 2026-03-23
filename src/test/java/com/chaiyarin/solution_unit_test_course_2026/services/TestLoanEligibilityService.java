package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.chaiyarin.solution_unit_test_course_2026.models.CustomerProfile;
import com.chaiyarin.solution_unit_test_course_2026.repositories.ICustomerProfileRepository;

@ExtendWith(MockitoExtension.class)
public class TestLoanEligibilityService {

    @Mock
    private ICustomerProfileRepository profileRepository;

    @InjectMocks
    private LoanEligibilityService service;

    @Test
    void dummy_test_isEligibleForLoan_throwsWhenRequestedAmountIsNotPositive() {
        // Arrange
        String customerId = "CUST001";

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.isEligibleForLoan(customerId, 0));

        // Assert
        assertEquals("Requested loan amount must be positive", exception.getMessage());
        verify(profileRepository, never()).findByCustomerId(customerId);
    }

    @Test
    void stub_test_isEligibleForLoan_returnsTrueWhenProfileMatchesAllRules() {
        // Arrange
        String customerId = "CUST100";
        double requestedAmount = 300000;
        CustomerProfile profile = new CustomerProfile(customerId, 30, 20000, 5000, true);
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.of(profile));

        // Act
        boolean eligible = service.isEligibleForLoan(customerId, requestedAmount);

        // Assert
        assertTrue(eligible);
        verify(profileRepository).findByCustomerId(customerId);
    }

    @Test
    void stub_test_isEligibleForLoan_returnsFalseWhenAgeIsOutOfRange() {
        // Arrange
        String customerId = "CUST101";
        CustomerProfile profile = new CustomerProfile(customerId, 19, 25000, 3000, true);
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.of(profile));

        // Act
        boolean eligible = service.isEligibleForLoan(customerId, 100000);

        // Assert
        assertFalse(eligible);
    }

    @Test
    void stub_test_isEligibleForLoan_returnsFalseWhenCreditScoreIsNotGood() {
        // Arrange
        String customerId = "CUST102";
        CustomerProfile profile = new CustomerProfile(customerId, 35, 25000, 3000, false);
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.of(profile));

        // Act
        boolean eligible = service.isEligibleForLoan(customerId, 100000);

        // Assert
        assertFalse(eligible);
    }

    @Test
    void stub_test_isEligibleForLoan_returnsFalseWhenDebtToIncomeRatioIsTooHigh() {
        // Arrange
        String customerId = "CUST103";
        CustomerProfile profile = new CustomerProfile(customerId, 35, 10000, 6000, true);
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.of(profile));

        // Act
        boolean eligible = service.isEligibleForLoan(customerId, 100000);

        // Assert
        assertFalse(eligible);
    }

    @Test
    void stub_test_isEligibleForLoan_returnsFalseWhenRequestedAmountExceedsLimit() {
        // Arrange
        String customerId = "CUST104";
        CustomerProfile profile = new CustomerProfile(customerId, 40, 20000, 2000, true);
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.of(profile));

        // Act
        boolean eligible = service.isEligibleForLoan(customerId, 800000);

        // Assert
        assertFalse(eligible);
    }

    @Test
    void mock_test_isEligibleForLoan_throwsWhenCustomerNotFound() {
        // Arrange
        String customerId = "CUST404";
        when(profileRepository.findByCustomerId(customerId)).thenReturn(Optional.empty());

        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> service.isEligibleForLoan(customerId, 100000));

        // Assert
        assertEquals("Customer not found: CUST404", exception.getMessage());
        verify(profileRepository).findByCustomerId(customerId);
    }

    @Test
    void mock_test_customerExists_verifyRepositoryCall() {
        // Arrange
        String customerId = "CUST002";
        when(profileRepository.existsByCustomerId(customerId)).thenReturn(true);

        // Act
        boolean exists = service.customerExists(customerId);

        // Assert
        assertTrue(exists);
        verify(profileRepository).existsByCustomerId(customerId);
    }
}