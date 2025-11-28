package com.spring_project.digital_banking_system.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public class User implements Serializable {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Role role;
    private BigDecimal balance;
    private String walletCode;

    public User() {}

    public User(String username, String email, String password, Role role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.balance = BigDecimal.ZERO;
        this.walletCode = generateWalletCode();
    }

    private String generateWalletCode() {
        return "WAL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getWalletCode() { return walletCode; }
    public void setWalletCode(String walletCode) { this.walletCode = walletCode; }
}
