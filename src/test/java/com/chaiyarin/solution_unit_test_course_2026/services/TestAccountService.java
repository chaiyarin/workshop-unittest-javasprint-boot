package com.chaiyarin.solution_unit_test_course_2026.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.chaiyarin.solution_unit_test_course_2026.models.Account;
import com.chaiyarin.solution_unit_test_course_2026.repositories.AccountRepository;
import com.chaiyarin.solution_unit_test_course_2026.repositories.IAccountRepository;

@ExtendWith(MockitoExtension.class)
public class TestAccountService {

    @Mock
    private IAccountRepository userRepository;

    @InjectMocks
    private AccountService service;

    @Test
    void dummy_test_getBankInfo_returnsFormattedMessage() {
        // Arrange
        when(userRepository.getBankName()).thenReturn("TISCO Bank");
        String expected = "Bank: TISCO Bank - Version 1.0";

        // Act
        String result = service.getBankInfo();

        // Assert
        assertEquals(expected, result);
        verify(userRepository).getBankName();
    }

    @Test
    void spy_test_getBankInfo_partialMockWithRealRepository() {
        // Arrange
        AccountRepository realRepository = new AccountRepository();
        AccountRepository spyRepository = spy(realRepository);
        doReturn("Demo Bank").when(spyRepository).getBankName();
        AccountService serviceWithSpy = new AccountService(spyRepository);
        String expected = "Bank: Demo Bank - Version 1.0";

        // Act
        String result = serviceWithSpy.getBankInfo();

        // Assert
        assertEquals(expected, result);
        verify(spyRepository).getBankName();
    }

    @Test
    void stub_test_checkBalance_returnsStubbedBalance() {
        // Arrange
        String accountNumber = "ACC777";
        when(userRepository.findByAccountNumber(accountNumber))
            .thenReturn(Optional.of(new Account(accountNumber, 9999.0, "Stub User")));

        // Act
        double balance = service.checkBalance(accountNumber);

        // Assert
        assertEquals(9999.0, balance);
    }

    @Test
    void mock_test_accountExists_verifyRepositoryCall() {
        // Arrange
        String accountNumber = "ACC002";
        when(userRepository.existsByAccountNumber(accountNumber)).thenReturn(true);

        // Act
        boolean exists = service.accountExists(accountNumber);

        // Assert
        assertTrue(exists);
        verify(userRepository).existsByAccountNumber(accountNumber);
    }
}
