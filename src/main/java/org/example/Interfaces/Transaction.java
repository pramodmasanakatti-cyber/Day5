package org.example.Interfaces;

public sealed interface Transaction permits TransferTransaction, CreditTransaction,  DebitTransaction {
    String id();
    double amount();
    long timestamp();
}
