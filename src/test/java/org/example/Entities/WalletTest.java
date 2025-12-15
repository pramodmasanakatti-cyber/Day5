package org.example.Entities;

import org.example.Interfaces.CreditTransaction;
import org.example.Interfaces.DebitTransaction;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {
@Test
    void shouldCalculateCorrectbalance() {
    Wallet wallet=new Wallet("W1");

    wallet.addTransacion(new CreditTransaction("1",1000,0));
    wallet.addTransacion(new DebitTransaction("2",200,0));
    assertEquals(800,wallet.getBalance());
}

@Test
    void shouldStoreTransactions() {
    Wallet wallet=new Wallet("1");
    wallet.addTransacion(new CreditTransaction("1",100,0));
    assertEquals(1,wallet.getTransactions().size());
}
}