package com.example;

import lombok.Getter;

import java.util.Date;

@Getter
public class Loan {
    private final Date actualDate;
    private double amount;

    public Loan(double amount) {
        this.actualDate = new Date();
        this.amount = amount;
    }

    public void payAmount(double amount) {
        this.amount -= amount;
    }

}
