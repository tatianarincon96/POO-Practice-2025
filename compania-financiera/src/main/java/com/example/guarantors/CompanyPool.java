package com.example.guarantors;

import com.example.clients.Company;
import lombok.Getter;

import java.util.List;

@Getter
public class CompanyPool implements Guarantor {
    private final String name;
    private final List<Company> companies;

    public CompanyPool(String name, List<Company> companies) {
        this.name = name;
        this.companies = companies;
    }

    public void addCompany(Company company) {
        this.companies.add(company);
    }

    public void addCompanies(List<Company> companies) {
        this.companies.addAll(companies);
    }

    @Override
    public double getMaximumLoanAmount(Company company) {
        return companies.stream().filter(c -> c.getSocialCapital() > company.getSocialCapital())
                .mapToDouble(Company::getSocialCapital).sum();
    }
}
