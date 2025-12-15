package org.example.Interfaces;

public record DebitTransaction(String id,double amount,long timestamp) implements Transaction {
}
