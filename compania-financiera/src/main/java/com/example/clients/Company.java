package com.example.clients;

import com.example.guarantors.Guarantor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Company extends Client {
    private double socialCapital;
    private Guarantor guarantor;

    public Company(String name, double socialCapital) {
        super(name);
        this.socialCapital = socialCapital;
    }

    @Override
    public double getMaximumLoanAmount() {
        return guarantor.getMaximumLoanAmount(this);
    }
}
