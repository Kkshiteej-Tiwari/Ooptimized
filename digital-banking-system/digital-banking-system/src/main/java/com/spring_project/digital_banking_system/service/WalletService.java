package com.spring_project.digital_banking_system.service;

import com.spring_project.digital_banking_system.model.*;
import com.spring_project.digital_banking_system.repository.DataRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WalletService {

    private final DataRepository dataRepository;

    public WalletService(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    public Map<String, Object> getBalance(Long userId) {
        User user = dataRepository.findUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Map<String, Object> response = new HashMap<>();
        response.put("walletCode", user.getWalletCode());
        response.put("balance", user.getBalance());
        return response;
    }

    public Map<String, Object> deposit(Long userId, Map<String, Object> request) {
        User user = dataRepository.findUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Object amountObj = request.get("amount");
        if (amountObj == null) {
            throw new IllegalArgumentException("Amount is required");
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(amountObj.toString());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Amount must be a valid number");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        BigDecimal newBalance = user.getBalance().add(amount);
        user.setBalance(newBalance);
        dataRepository.saveUser(user);

        Transaction transaction = new Transaction(
                null,
                user.getId(),
                amount,
                TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS
        );
        dataRepository.saveTransaction(transaction);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Deposit successful");
        response.put("newBalance", newBalance);
        response.put("transactionId", transaction.getId());
        return response;
    }

    public Map<String, Object> withdraw(Long userId, Map<String, Object> request) {
        User user = dataRepository.findUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Object amountObj = request.get("amount");
        if (amountObj == null) {
            throw new IllegalArgumentException("Amount is required");
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(amountObj.toString());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Amount must be a valid number");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (user.getBalance().compareTo(amount) < 0) {
            Transaction failedTransaction = new Transaction(
                    user.getId(),
                    null,
                    amount,
                    TransactionType.WITHDRAWAL,
                    TransactionStatus.FAILED
            );
            dataRepository.saveTransaction(failedTransaction);
            throw new RuntimeException("Insufficient balance");
        }

        BigDecimal newBalance = user.getBalance().subtract(amount);
        user.setBalance(newBalance);
        dataRepository.saveUser(user);

        Transaction transaction = new Transaction(
                user.getId(),
                null,
                amount,
                TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS
        );
        dataRepository.saveTransaction(transaction);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Withdrawal successful");
        response.put("newBalance", newBalance);
        response.put("transactionId", transaction.getId());
        return response;
    }

}