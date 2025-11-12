package com.example;

import com.example.clients.Client;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class FinancialTest {

    static class TestClient extends Client {
        TestClient(String name) {
            super(name);
        }

        @Override
        public double getMaximumLoanAmount() {
            return 200;
        }
    }

    @Test
    void payOldestLoan() throws InterruptedException {
        Financial financial = new Financial();
        TestClient client = new TestClient("NN");
        financial.addClient(client);

        Loan older = new Loan(50);
        client.addLoad(older);

        Thread.sleep(5);

        Loan newer = new Loan(30);
        client.addLoad(newer);

        double olderBefore = older.getAmount();
        double newerBefore = newer.getAmount();

        financial.charge(client, 20);

        Loan oldestAfter = client.getLoans().stream()
                .min(Comparator.comparing(Loan::getActualDate))
                .orElseThrow();

        assertEquals(olderBefore - 20, oldestAfter.getAmount(), 1e-6);
        client.getLoans().stream()
                .filter(l -> l != oldestAfter)
                .forEach(l -> assertEquals(newerBefore, l.getAmount(), 1e-6));
    }

    @Test
    void maximumLoanAmountFor() {
        Financial financial = new Financial();
        TestClient client = new TestClient("NN");
        financial.addClient(client);

        client.addLoad(new Loan(50));
        client.addLoad(new Loan(30));

        assertEquals(120.0, financial.maximumLoanAmountFor(client), 1e-6);
    }

    @Test
    void giveLoanTo() {
        Financial financial = new Financial();
        TestClient client = new TestClient("A");
        financial.addClient(client);

        assertEquals(0, client.getLoans().size());
        assertEquals(0, financial.getLoans().size());

        financial.giveLoanTo(client, 100);

        assertEquals(1, client.getLoans().size());
        assertEquals(1, financial.getLoans().size());
        assertEquals(100.0, client.getLoans().get(0).getAmount(), 1e-6);
    }

    @Test
    void charge() {
        Financial financial = new Financial();
        TestClient client = new TestClient("NN");
        financial.addClient(client);

        client.addLoad(new Loan(50)); // préstamo más antiguo
        client.addLoad(new Loan(30));

        assertEquals(120.0, financial.maximumLoanAmountFor(client), 1e-6);

        financial.charge(client, 20); // paga 20 al préstamo más antiguo

        assertEquals(140.0, financial.maximumLoanAmountFor(client), 1e-6);
    }
}