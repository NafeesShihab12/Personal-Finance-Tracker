package com.example.personal_finance_tracker.Service;

import com.example.personal_finance_tracker.Model.Transaction;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final List<Transaction> transactions = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public TransactionService() {
        transactions.add(new Transaction(counter.incrementAndGet(), "Salary", 3000.00, "income", "2025-10-01"));
        transactions.add(new Transaction(counter.incrementAndGet(), "Groceries", 150.00, "expense", "2025-10-10"));
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public Optional<Transaction> getTransactionById(Long id) {
        return transactions.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public Transaction addTransaction(Transaction transaction) {
        transaction.setId(counter.incrementAndGet());
        transactions.add(transaction);
        return transaction;
    }

    public boolean updateTransaction(Long id, Transaction updatedTransaction) {
        Optional<Transaction> optionalTransaction = getTransactionById(id);
        if (optionalTransaction.isPresent()) {
            Transaction existing = optionalTransaction.get();
            existing.setTitle(updatedTransaction.getTitle());
            existing.setAmount(updatedTransaction.getAmount());
            existing.setType(updatedTransaction.getType());
            existing.setDate(updatedTransaction.getDate());
            return true;
        }
        return false;
    }

    public boolean deleteTransaction(Long id) {
        return transactions.removeIf(t -> t.getId().equals(id));
    }

    public List<Transaction> getTransactionsByType(String type) {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}