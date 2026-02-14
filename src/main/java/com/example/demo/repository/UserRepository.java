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


    // ========== KEEP ALL YOUR EXISTING METHODS ==========
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    Optional<User> findByProviderAndProviderId(String provider, String providerId);
    
    // ========== ADD THESE NEW METHODS ==========
    
    @Query("SELECT COUNT(DISTINCT e.user) FROM Expense e " +
           "WHERE e.expenseDate >= :sinceDate")
    long countActiveUsers(@Param("sinceDate") LocalDate sinceDate);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.createdAt >= :date")
    long countUsersCreatedAfter(@Param("date") LocalDate date);
    
    /**
     * Find users by name or email containing search term (for search)
     */
    Page<User> findByNameContainingOrEmailContaining(
        String name, 
        String email, 
        Pageable pageable
    );
  
    
  
   Page<User> findByStatus(String status, Pageable pageable);
    
    /**
     * Find users by status (for filtering)
     */
   
    
    /**
     * Count users created after a specific date
     */

    
    /**
     * Count users created before a specific date (for revenue growth)
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.createdAt <= :date")
    long countUsersCreatedBefore(@Param("date") LocalDate date);
}
