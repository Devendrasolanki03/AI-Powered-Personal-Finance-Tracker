package com.example.demo.repository;

import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.*;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);

	Optional<User> findByProviderAndProviderId(String provider, String providerId);

	@Query("SELECT COUNT(DISTINCT e.user) FROM Expense e " + "WHERE e.expenseDate >= :sinceDate")
	long countActiveUsers(@Param("sinceDate") LocalDate sinceDate);

	@Query("SELECT COUNT(u) FROM User u WHERE u.createdAt >= :date")
	long countUsersCreatedAfter(@Param("date") LocalDate date);

	Page<User> findByNameContainingOrEmailContaining(String name, String email, Pageable pageable);

	Page<User> findByStatus(String status, Pageable pageable);

	@Query("SELECT COUNT(u) FROM User u WHERE u.createdAt <= :date")
	long countUsersCreatedBefore(@Param("date") LocalDate date);

	Page<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email, Pageable pageable);

	
	@Query("SELECT u FROM User u WHERE " + "(LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%')) OR "
			+ "LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))) AND " + "u.status = :status")
	Page<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseAndStatus(@Param("search") String name,
			@Param("search") String email, @Param("status") String status, Pageable pageable);


	long countByStatus(String status);


	long countByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
	
}
