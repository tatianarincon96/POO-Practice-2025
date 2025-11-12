package com.example.clients;

import com.example.Asset;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class EmployeeTest {
    Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee("Juan", 3);
        employee.registerAssets(List.of(new Asset("Casa", 160), new Asset("Auto", 25), new Asset("Otro", 15)));
    }

    @Test
    void getTotalAmountOfRegisteredAssets() {
        assert employee.getTotalAmountOfRegisteredAssets() == 200;
    }

    @Test
    void getMaximumLoanAmount() {
        assert employee.getMaximumLoanAmount() == 140;
    }
}