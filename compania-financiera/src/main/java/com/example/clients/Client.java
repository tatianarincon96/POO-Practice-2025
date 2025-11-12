package com.example.clients;

import com.example.Loan;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
public abstract class Client {
    private final String name;
    private final List<Loan> loans;

    public Client(String name) {
        this.name = name;
        this.loans = new ArrayList<>();
    }

    public void addLoad(Loan loan) {
        this.loans.add(loan);
    }

    public void payAmount(double amount) {
        getLoans().stream()
                .min(Comparator.comparing(Loan::getActualDate))
                .ifPresentOrElse(
                        l -> l.payAmount(amount),
                        () -> {
                            throw new IllegalArgumentException("No Loans to pay");
                        }
                );
    }

    abstract public double getMaximumLoanAmount();

    public double getPossibleLoanAmount() {
        return getMaximumLoanAmount() - getLoans().stream().mapToDouble(Loan::getAmount).sum();
    }
}
