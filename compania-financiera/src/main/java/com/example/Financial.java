package com.example;

import com.example.clients.Client;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Financial {
    private final List<Client> clients;
    private final List<Loan> loans;

    public Financial() {
        this.clients = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    public void addClient(Client client) {
        this.clients.add(client);
    }

    public void addLoan(Loan loan) {
        this.loans.add(loan);
    }

    public double maximumLoanAmountFor(Client client) {
        if (isClient(client)) {
            return client.getPossibleLoanAmount();
        } else {
            throw new IllegalArgumentException("Client not found");
        }
    }

    public void giveLoanTo(Client client, double amount) {
        Loan loan = new Loan(amount);
        client.addLoad(loan);
        this.addLoan(loan);
    }

    public void charge(Client client, double amount) {
        client.payAmount(amount);
    }

    private boolean isClient(Client client) {
        return this.clients.contains(client);
    }
}
