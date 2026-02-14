package com.example.demo.service;



import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.*;

@Service
public class AdminUsersService {

    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;
    private final BudgetRepository budgetRepository;
    private final AiInsightRepository insightRepository;

    public AdminUsersService(
            UserRepository userRepository,
            ExpenseRepository expenseRepository,
            BudgetRepository budgetRepository,
            AiInsightRepository insightRepository) {
        this.userRepository = userRepository;
        this.expenseRepository = expenseRepository;
        this.budgetRepository = budgetRepository;
        this.insightRepository = insightRepository;
    }

    public Page<Map<String, Object>> getAllUsers(
            Pageable pageable, String search, String status) {
        
        Page<User> users;
        
        if (search != null && !search.isEmpty()) {
            users = userRepository.findByNameContainingOrEmailContaining(
                search, search, pageable);
        } else if (status != null && !status.isEmpty()) {
            users = userRepository.findByStatus(status, pageable);
        } else {
            users = userRepository.findAll(pageable);
        }

        return users.map(this::mapUserToDTO);
    }

    public Map<String, Object> getUserDetails(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        Map<String, Object> details = new HashMap<>();
        details.put("userId", user.getUserId());
        details.put("name", user.getName());
        details.put("email", user.getEmail());
        details.put("city", user.getCity());
        details.put("state", user.getState());
        details.put("country", user.getCountry());
        
        // Calculate totals
        Double totalExpenses = expenseRepository.getTotalExpensesByUserId(userId);
        Long expenseCount = expenseRepository.countByUser_UserId(userId);
        Long budgetCount = budgetRepository.countByUser_UserId(userId);
        Long insightCount = insightRepository.countByUser_UserId(userId);
        
        details.put("totalExpenses", totalExpenses != null ? totalExpenses : 0.0);
        details.put("expenseCount", expenseCount);
        details.put("budgetCount", budgetCount);
        details.put("aiInsightCount", insightCount);
        details.put("status", user.getStatus() != null ? user.getStatus() : "ACTIVE");
        details.put("createdAt", user.getCreatedAt());

        return details;
    }

    public Map<String, Object> blockUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setStatus("BLOCKED");
        userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User blocked successfully");
        response.put("userId", userId);
        response.put("status", "BLOCKED");
        
        return response;
    }

    public Map<String, Object> unblockUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setStatus("ACTIVE");
        userRepository.save(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User unblocked successfully");
        response.put("userId", userId);
        response.put("status", "ACTIVE");
        
        return response;
    }

    private Map<String, Object> mapUserToDTO(User user) {
        Map<String, Object> dto = new HashMap<>();
        dto.put("userId", user.getUserId());
        dto.put("name", user.getName());
        dto.put("email", user.getEmail());
        dto.put("city", user.getCity());
        dto.put("state", user.getState());
        dto.put("country", user.getCountry());
        dto.put("location", user.getCity() + ", " + user.getState());
        
        Double totalExpenses = expenseRepository.getTotalExpensesByUserId(user.getUserId());
        dto.put("totalExpenses", totalExpenses != null ? totalExpenses : 0.0);
        dto.put("status", user.getStatus() != null ? user.getStatus() : "ACTIVE");
        dto.put("createdAt", user.getCreatedAt());
        
        return dto;
    }
}