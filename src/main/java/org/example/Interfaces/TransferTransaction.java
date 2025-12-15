package org.example.Interfaces;

public record TransferTransaction(String id, double amount, long timestamp,String fromWalletId,String toWalletId) implements Transaction {
}
