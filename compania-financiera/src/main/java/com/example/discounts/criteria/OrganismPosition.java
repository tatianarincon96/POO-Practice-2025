package com.example.discounts.criteria;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganismPosition implements DiscountCriteria {
    private OrganismType organismType;
    private double discountPerSituation;

    public OrganismPosition(OrganismType organismType) {
        this.organismType = organismType;
        this.discountPerSituation = organismType.getPercentageOfDiscount();
    }

    @Override
    public double getDiscount() {
        return this.discountPerSituation;
    }
}
