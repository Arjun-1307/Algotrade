package service;

import java.util.ArrayList;
import java.util.List;

import model.Transaction;

public class TransactionManager {

    private List<Transaction>
            transactions =
            new ArrayList<>();

    public void addTransaction(
            Transaction transaction) {

        new util.DataManager().saveTransaction(transaction);

        transactions.add(
                transaction);
    }

    public void loadTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    
    public int getTransactionCount() {

        return transactions.size();
    }

    public void displayTransactions() {

        if(transactions.isEmpty()) {

            System.out.println(
                    "No Transactions Found");

            return;
        }

        System.out.println(
                "\n===== TRANSACTION HISTORY =====");

        for(Transaction transaction
                : transactions) {

            System.out.println(
                    transaction);
        }
    }
}