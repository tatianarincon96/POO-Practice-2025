package com.example.clients;

import com.example.Loan;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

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
    void calculaMontoMaximoDisponibleCorrectamente() {
        TestClient client = new TestClient("NN");
        client.addLoad(new Loan(50));
        client.addLoad(new Loan(30));

        assertEquals(120.0, client.getPossibleLoanAmount(), 1e-6);
    }
}
