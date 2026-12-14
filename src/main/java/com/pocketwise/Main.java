package com.pocketwise;

import model.Category;
import model.Transaction;
import model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

import service.TransactionManager;

public class Main {

    public static void main(String[] args) {

        Transaction transaction = new Transaction(
                1,
                "Groceries",
                new BigDecimal("45.50"),
                TransactionType.EXPENSE,
                Category.FOOD,
                LocalDate.now()
        );

        System.out.println("Transaction Details");
        System.out.println("-------------------");
        System.out.println("ID: " + transaction.getId());
        System.out.println("Title: " + transaction.getTitle());
        System.out.println("Amount: €" + transaction.getAmount());
        System.out.println("Type: " + transaction.getType());
        System.out.println("Category: " + transaction.getCategory());
        System.out.println("Date: " + transaction.getDate());


        TransactionManager manager = new TransactionManager();

        manager.addTransaction(transaction);

        System.out.println("All Transactions:");

        for (Transaction t : manager.getAllTransactions()) {
            System.out.println(t.getTitle() + " - " + t.getAmount() + " €");
        }
    }
}