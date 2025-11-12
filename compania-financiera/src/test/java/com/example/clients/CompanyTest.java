package com.example.clients;

import com.example.guarantors.CompanyPool;
import com.example.guarantors.GuaranteeFund;
import com.example.guarantors.Guarantor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class CompanyTest {
    Guarantor guarantor;
    Company company;

    @BeforeEach
    void setUp() {
        company = new Company("Necesito Mosca", 50);
    }

    @Test
    void getMaximumLoanAmountGuaranteeFund() {
        guarantor = new GuaranteeFund("Buitrex", 80);
        company.setGuarantor(guarantor);
        assert company.getMaximumLoanAmount() == 100;
    }

    @Test
    void getMaximumLoanAmountCompanyPool() {
        List<Company> companies = List.of(
                new Company("SojaSantafesina", 60),
                new Company("SojaEntrerriana", 40),
                new Company("SojaBonaerense", 90));
        guarantor = new CompanyPool("Soja para todos", companies);
        company.setGuarantor(guarantor);
        assert company.getMaximumLoanAmount() == 150;
    }
}