package com.example.guarantors;

import com.example.clients.Company;

public interface Guarantor {
    double getMaximumLoanAmount(Company company);
}
