package com.example.clients;

import com.example.discounts.criteria.DiscountCriteria;
import com.example.discounts.criteria.OrganismPosition;
import com.example.discounts.criteria.OrganismType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PublicOrganization extends Client {
    private DiscountCriteria discountCriteria;
    private OrganismType organismType;
    private double agreedAmount;

    public PublicOrganization(String name, OrganismType organismType, double agreedAmount) {
        super(name);
        this.organismType = organismType;
        this.agreedAmount = agreedAmount;
        this.discountCriteria = new OrganismPosition(organismType);
    }

    @Override
    public double getMaximumLoanAmount() {
        return agreedAmount * (1 - discountCriteria.getDiscount());
    }
}
