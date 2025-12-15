package org.example.Entities;

import org.example.Interfaces.DebitTransaction;
import org.example.Interfaces.Transaction;

import java.util.ArrayList;
import java.util.List;

public class Wallet {
    public final String walletId;

    public Wallet(String walletId) {
        this.walletId = walletId;
    }

    public final List<Transaction>  transactions=new ArrayList<>();

    public String getWalletId() {
        return walletId;
    }

    public List<Transaction> getTransactions() {
        return List.copyOf(transactions);
    }
    public void addTransacion(Transaction t) {
        transactions.add(t);
    }
    public double getBalance() {
        return transactions.stream()
                .mapToDouble(tx->tx instanceof DebitTransaction?-tx.amount() : tx.amount())
                .sum();
    }
}
