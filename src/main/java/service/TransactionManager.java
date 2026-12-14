package service;

import model.Transaction;
import model.TransactionType;
import model.Category;

import java.math.BigDecimal;
import java.util.ArrayList;

public class TransactionManager {

    //List of all Transactions
    private ArrayList<Transaction> transactions = new ArrayList<>();

    //add a new Transaction
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    //return all Transactions
    public ArrayList<Transaction> getAllTransactions() {
        return transactions;
    }

    //delete a Teansaction, if it is not found return false
    public boolean deleteTransaction(int id) {

        for(int i = 0; i<transactions.size(); i++){
            if(transactions.get(i).getId() == id){
                transactions.remove(i);
                return true;
            }
        }
        return false;
    }

    //Update a Transaction if it is not found return false
    public boolean editTransaction(int id, Transaction updatedTransaction) {

        for(int i = 0; i < transactions.size(); i++){
            if(transactions.get(i).getId() == id){
                transactions.set(i,updatedTransaction);
                return true;
            }
        }
        return  false;
    }

    // Filter the Transaction by the type
    public ArrayList<Transaction> getTransactionsByType(TransactionType type) {

        ArrayList<Transaction> filtered = new ArrayList<>();
        for(int i = 0; i < transactions.size(); i++){

            if(transactions.get(i).getType() == type){

                filtered.add(transactions.get(i));
            }
        }

        return filtered;
    }


    //filter the Transacion by the Category
    public ArrayList<Transaction> getTransactionsByCategory(Category category) {

        ArrayList<Transaction> filtered = new ArrayList<>();
        for(int i = 0; i < transactions.size(); i++){

            if(transactions.get(i).getCategory() == category){

                filtered.add(transactions.get(i));
            }
        }

        return filtered;
    }

    // return the totall Income
    public BigDecimal getTotalIncome() {

        BigDecimal result = new BigDecimal("0.0");

        for(int i = 0; i < transactions.size(); i++){

            if(transactions.get(i).getType() == TransactionType.INCOME){

                result = result.add(transactions.get(i).getAmount());
            }
        }

        return result;
    }

    // return the totall Extence
    public BigDecimal getTotalExpenses() {

        BigDecimal result = new BigDecimal("0.0");

        for(int i = 0; i < transactions.size(); i++){

            if(transactions.get(i).getType() == TransactionType.EXPENSE){

                result = result.add(transactions.get(i).getAmount());
            }
        }

        return result;
    }

    //return the balance
    public BigDecimal getBalance() {

        return getTotalIncome().subtract(getTotalExpenses());

    }



}
