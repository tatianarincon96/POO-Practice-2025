package com.example.clients;

import com.example.discounts.criteria.OrganismType;
import com.example.guarantors.CompanyPool;
import com.example.guarantors.GuaranteeFund;
import com.example.guarantors.Guarantor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PublicOrganizationTest {
    PublicOrganization publicOrganization;

    @BeforeEach
    void setUp() {
        publicOrganization = new PublicOrganization("AFSCA", OrganismType.NATIONAL_EXECUTIVE_BRANCH, 100);
    }

    @Test
    void getMaximumLoanAmount() {
        assert publicOrganization.getMaximumLoanAmount() == 90;
    }
}