package org.example.ReportServices;

import org.example.Entities.Wallet;
import org.example.Interfaces.CreditTransaction;
import org.example.Interfaces.Transaction;

public class WalletReportService {
    public static double totalCredits(Wallet wallet) {
        return wallet.getTransactions().stream()
                .filter(tx->tx instanceof CreditTransaction)
                .mapToDouble(Transaction::amount)
                .sum();
    }
    public static long transactionCount(Wallet wallet) {
        return wallet.getTransactions().size();
    }
}
