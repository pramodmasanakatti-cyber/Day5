package org.example;

import org.example.Entities.User;
import org.example.Entities.Wallet;
import org.example.Interfaces.CreditTransaction;
import org.example.Interfaces.DebitTransaction;
import org.example.Repositories.InMemoryRepository;
import org.example.Repositories.Repository;

import java.time.Instant;
import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Repository<String, User> userRepository=new InMemoryRepository<>();
        Repository<String, Wallet> walletRepository=new InMemoryRepository<>();

        User user=new User("U1","Pramod");
        Wallet wallet=new Wallet("W1");

        userRepository.save(user.userId(),user);
        walletRepository.save(wallet.getWalletId(),wallet);
        wallet.addTransacion(new CreditTransaction(UUID.randomUUID().toString(),1000, Instant.now().toEpochMilli()));
        wallet.addTransacion(new DebitTransaction(UUID.randomUUID().toString(),250,Instant.now().toEpochMilli()));

        System.out.println("User name: " + user.name());
        System.out.println("Wallet balance: " + wallet.getBalance());
        System.out.println("Credit count: " + wallet.getTransactions().stream().filter(tx->tx instanceof CreditTransaction).count());
        }

}