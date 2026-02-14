package com.example.demo.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = true)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // 🔥 LOCATION FIELDS
    private String city;
    private String state;
    private String country;

    // 🔥 OAUTH2 FIELDS
    private String provider;   // LOCAL, GOOGLE
    private String providerId; // Google unique ID

    // ✅ ADMIN PANEL REQUIREMENT - Track creation date
    @Column(nullable = false, updatable = false)
    private LocalDate createdAt;

    // ✅ ADMIN PANEL REQUIREMENT - User status
    @Column(length = 20)
    private String status = "ACTIVE"; // ACTIVE, BLOCKED, INACTIVE

    // ================= CONSTRUCTORS =================

    public User() {}

    public User(Long userId, String name, String email, String password, Role role,
                String city, String state, String country, String provider, String providerId) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.city = city;
        this.state = state;
        this.country = country;
        this.provider = provider;
        this.providerId = providerId;
    }

    // ✅ AUTO-SET createdAt ON INSERT
    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDate.now();
        }
        if (this.status == null) {
            this.status = "ACTIVE";
        }
    }

    // ================= GETTERS & SETTERS =================

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    // ✅ STATUS GETTER/SETTER
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}