package com.example.discounts.criteria;

import lombok.Getter;

@Getter
public enum OrganismType {
    AUTONOMOUS_ENTITY(0.05),
    GCBA(0.1),
    JUDICIARY(0.2),
    NATIONAL_EXECUTIVE_BRANCH(0.1);

    private double percentageOfDiscount;

    OrganismType(Double percentageOfDiscount) {
        this.percentageOfDiscount = percentageOfDiscount;
    }

    public void setPercentageOfDiscount(double percentageOfDiscount) {
        this.percentageOfDiscount = percentageOfDiscount;
    }

}
