package com.chaiyarin.solution_unit_test_course_2026.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllAccounts_shouldReturn200AndListOfAccounts() throws Exception {
    }

    @Test
    void getAccountByNumber_existingAccount_shouldReturn200() throws Exception {
    }

    @Test
    void getAccountByNumber_nonExisting_shouldReturn404() throws Exception {
    }

    @Test
    void createAccount_validData_shouldReturn201() throws Exception {
    }

    @Test
    void deposit_positiveAmount_shouldReturn200AndNewBalance() throws Exception {
    }

    @Test
    void deposit_negativeAmount_shouldReturn400() throws Exception {
    }

    @Test
    void deleteAccount_shouldReturn204() throws Exception {
    }
}
