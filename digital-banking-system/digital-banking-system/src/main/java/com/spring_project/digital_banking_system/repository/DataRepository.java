package com.spring_project.digital_banking_system.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.spring_project.digital_banking_system.model.Transaction;
import com.spring_project.digital_banking_system.model.User;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DataRepository {

    private final ObjectMapper objectMapper;
    private static final String DATA_DIR = "data/";
    private static final String USERS_FILE = "users.json";
    private static final String TRANSACTIONS_FILE = "transactions.json";

    public DataRepository() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    public List<User> findAllUsers() {
        return readFromFile(USERS_FILE, new TypeReference<List<User>>() {});
    }

    public Optional<User> findUserById(Long id) {
        return findAllUsers().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public Optional<User> findUserByUsername(String username) {
        return findAllUsers().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }

    public User saveUser(User user) {
        List<User> users = findAllUsers();
        
        if (user.getId() == null) {
            user.setId(getNextId(users));
            users.add(user);
        } else {
            users.removeIf(u -> u.getId().equals(user.getId()));
            users.add(user);
        }
        
        writeToFile(USERS_FILE, users);
        return user;
    }

    public List<Transaction> findAllTransactions() {
        return readFromFile(TRANSACTIONS_FILE, new TypeReference<List<Transaction>>() {});
    }

    public Transaction saveTransaction(Transaction transaction) {
        List<Transaction> transactions = findAllTransactions();
        
        if (transaction.getId() == null) {
            transaction.setId(getNextId(transactions));
            transactions.add(transaction);
        } else {
            transactions.removeIf(t -> t.getId().equals(transaction.getId()));
            transactions.add(transaction);
        }
        
        writeToFile(TRANSACTIONS_FILE, transactions);
        return transaction;
    }

    private <T> List<T> readFromFile(String fileName, TypeReference<List<T>> typeReference) {
        try {
            File file = new File(DATA_DIR + fileName);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(file, typeReference);
        } catch (IOException e) {
            System.err.println("Error reading from file: " + fileName + " - " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private <T> void writeToFile(String fileName, List<T> data) {
        try {
            File file = new File(DATA_DIR + fileName);
            objectMapper.writeValue(file, data);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + fileName + " - " + e.getMessage());
            throw new RuntimeException("Failed to write to file: " + fileName, e);
        }
    }

    private Long getNextId(List<?> items) {
        if (items.isEmpty()) {
            return 1L;
        }
        return items.size() + 1L;
    }
}
