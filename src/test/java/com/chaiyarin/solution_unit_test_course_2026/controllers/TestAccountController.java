package com.chaiyarin.solution_unit_test_course_2026.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class TestAccountController {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllAccounts_shouldReturn200AndListOfAccounts() throws Exception {
        // Arrange
        // (hard-coded data in controller — no setup needed)

        // Act & Assert
        mockMvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].accountNumber").value("ACC001"));
    }

    @Test
    void getAccountByNumber_existingAccount_shouldReturn200() throws Exception {
        // Arrange
        String accountNumber = "ACC001";

        // Act & Assert
        mockMvc.perform(get("/api/accounts/{accountNumber}", accountNumber))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ownerName").value("Chaiyarin Niamsuwan"));
    }

    @Test
    void getAccountByNumber_nonExisting_shouldReturn404() throws Exception {
        // Arrange
        String accountNumber = "ACC999";

        // Act & Assert
        mockMvc.perform(get("/api/accounts/{accountNumber}", accountNumber))
                .andExpect(status().isNotFound());
    }

    @Test
    void createAccount_validData_shouldReturn201() throws Exception {
        // Arrange
        String requestBody = "{\"accountNumber\":\"ACC004\",\"balance\":2000.0,\"ownerName\":\"New User\"}";

        // Act & Assert
        mockMvc.perform(post("/api/accounts")
                .contentType("application/json")
                .content(requestBody))
                .andExpect(status().isCreated());
    }

    @Test
    void deposit_positiveAmount_shouldReturn200AndNewBalance() throws Exception {
        // Arrange
        String accountNumber = "ACC001";
        double amount = 1000.0;

        // Act & Assert
        mockMvc.perform(put("/api/accounts/{accountNumber}/deposit", accountNumber)
                .param("amount", String.valueOf(amount)))
                .andExpect(status().isOk())
                .andExpect(content().string("6000.0")); // 5000 + 1000
    }

    @Test
    void deposit_negativeAmount_shouldReturn400() throws Exception {
        // Arrange
        String accountNumber = "ACC001";
        double amount = -500.0;

        // Act & Assert
        mockMvc.perform(put("/api/accounts/{accountNumber}/deposit", accountNumber)
                .param("amount", String.valueOf(amount)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteAccount_shouldReturn204() throws Exception {
        // Arrange
        String accountNumber = "ACC001";

        // Act & Assert
        mockMvc.perform(delete("/api/accounts/{accountNumber}", accountNumber))
                .andExpect(status().isNoContent());
    }
}
