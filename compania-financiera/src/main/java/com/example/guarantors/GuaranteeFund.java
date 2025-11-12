package com.example.guarantors;

import com.example.clients.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuaranteeFund implements Guarantor {
    private String name;
    private double amount;

    public GuaranteeFund(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    @Override
    public double getMaximumLoanAmount(Company company) {
        return 2 * Double.min(company.getSocialCapital(), amount);
    }
}
