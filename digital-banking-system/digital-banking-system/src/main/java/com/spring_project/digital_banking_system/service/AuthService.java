package com.spring_project.digital_banking_system.service;

import com.spring_project.digital_banking_system.model.Role;
import com.spring_project.digital_banking_system.model.User;
import com.spring_project.digital_banking_system.repository.DataRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {
    private final DataRepository dataRepository;

    public AuthService(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    private String normalize(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    public Map<String, Object> register(Map<String, String> request) {
        String username = normalize(request.get("username"));
        String email = normalize(request.get("email"));
        String password = request.get("password");

        if (username == null || email == null || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("All fields are required");
        }

        if (dataRepository.findUserByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        Role role = Role.USER;
        User user = new User( username, email, password, role );
        dataRepository.saveUser(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfully");
        response.put("username", user.getUsername());
        response.put("role", user.getRole());
        response.put("walletCode", user.getWalletCode());
        return response;
    }

    public Map<String, Object> login(Map<String, String> request, HttpServletRequest httpRequest) {
        String username = normalize(request.get("username"));
        String password = request.get("password");

        if (username == null || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Username and password are required");
        }

        Optional<User> userOpt = dataRepository.findUserByUsername(username);
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        User user = userOpt.get();
        if (!password.equals(user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("userId", user.getId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole().name());

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        null,
                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful");
        response.put("username", user.getUsername());
        response.put("role", user.getRole());
        response.put("sessionId", session.getId());
        if (user.getWalletCode() != null) response.put("walletCode", user.getWalletCode());
        return response;
    }

    public Map<String, Object> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
        SecurityContextHolder.clearContext();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logout successful");
        return response;
    }

    public Long getCurrentUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            Long userId = (Long) session.getAttribute("userId");
            if (userId != null) return userId;
        }
        throw new IllegalStateException("No active session found");
    }
}