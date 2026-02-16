
package com.example.demo.service;

import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.UserDetailsDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.*;

@Service
public class AdminUsersService {

	private final UserRepository userRepository;
	private final ExpenseRepository expenseRepository;
	private final BudgetRepository budgetRepository;
	private final AiInsightRepository insightRepository;

	public AdminUsersService(UserRepository userRepository, ExpenseRepository expenseRepository,
			BudgetRepository budgetRepository, AiInsightRepository insightRepository) {
		this.userRepository = userRepository;
		this.expenseRepository = expenseRepository;
		this.budgetRepository = budgetRepository;
		this.insightRepository = insightRepository;
	}

	/**
	 * Get all users with pagination, search, and status filter
	 */
	public Page<UserDetailsDTO> getAllUsers(Pageable pageable, String search, String status) {
		Page<User> users;

		// Apply filters
		if (search != null && !search.trim().isEmpty() && status != null && !status.trim().isEmpty()) {
			// Both search and status filter
			users = userRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseAndStatus(search.trim(),
					search.trim(), status, pageable);
		} else if (search != null && !search.trim().isEmpty()) {
			// Only search filter
			users = userRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search.trim(),
					search.trim(), pageable);
		} else if (status != null && !status.trim().isEmpty()) {
			// Only status filter
			users = userRepository.findByStatus(status, pageable);
		} else {
			// No filters
			users = userRepository.findAll(pageable);
		}

		// Convert to DTO
		return users.map(this::convertToDTO);
	}

	/**
	 * Get user details by ID with full statistics
	 */
	public UserDetailsDTO getUserDetails(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		UserDetailsDTO dto = convertToDTO(user);

		// Add detailed statistics
		Long expenseCount = expenseRepository.countByUser_UserId(userId);
		Long budgetCount = budgetRepository.countByUser_UserId(userId);
		Long insightCount = insightRepository.countByUser_UserId(userId);

		dto.setExpenseCount(expenseCount != null ? expenseCount.intValue() : 0);

		return dto;
	}

	/**
	 * Block a user
	 */
	@Transactional
	public Map<String, Object> blockUser(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		if ("BLOCKED".equals(user.getStatus())) {
			throw new IllegalStateException("User is already blocked");
		}

		user.setStatus("BLOCKED");
		userRepository.save(user);

		Map<String, Object> response = new HashMap<>();
		response.put("success", true);
		response.put("message", "User blocked successfully");
		response.put("userId", userId);
		response.put("status", "BLOCKED");

		return response;
	}

	/**
	 * Unblock a user
	 */
	@Transactional
	public Map<String, Object> unblockUser(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		if ("ACTIVE".equals(user.getStatus())) {
			throw new IllegalStateException("User is already active");
		}

		user.setStatus("ACTIVE");
		userRepository.save(user);

		Map<String, Object> response = new HashMap<>();
		response.put("success", true);
		response.put("message", "User unblocked successfully");
		response.put("userId", userId);
		response.put("status", "ACTIVE");

		return response;
	}

	/**
	 * Delete a user permanently Cascades to delete all related data (expenses,
	 * budgets, insights, etc.)
	 */
	@Transactional
	public Map<String, Object> deleteUser(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

		// Delete user (cascade will handle related entities)
		userRepository.delete(user);

		Map<String, Object> response = new HashMap<>();
		response.put("success", true);
		response.put("message", "User deleted successfully");
		response.put("userId", userId);

		return response;
	}

	/**
	 * Convert User entity to DTO with calculated fields
	 */
	private UserDetailsDTO convertToDTO(User user) {
		UserDetailsDTO dto = new UserDetailsDTO();
		dto.setUserId(user.getUserId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		dto.setCity(user.getCity());
		dto.setState(user.getState());
		dto.setCountry(user.getCountry());
		dto.setStatus(user.getStatus() != null ? user.getStatus() : "ACTIVE");

		// Calculate total expenses using repository query (more efficient)
		Double totalExpenses = expenseRepository.getTotalExpensesByUserId(user.getUserId());
		dto.setTotalExpenses(totalExpenses != null ? totalExpenses : 0.0);

		// Calculate total income (if you have income repository)
		// Double totalIncome =
		// incomeRepository.getTotalIncomeByUserId(user.getUserId());
		// dto.setTotalIncome(totalIncome != null ? totalIncome : 0.0);

		return dto;
	}
}