package org.example.Interfaces;

public record  CreditTransaction(String id,double amount,long timestamp) implements Transaction {
}
