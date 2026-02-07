package com.interview.ecommerce.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Users") // Explicit table name as per requirements
@Data
public class User {

    @Id
    @Column(name = "UserID") // Explicit column name
    private String userId; // Usually IDs are Long/UUID, but prompt says "UserID (PK)". Let's use String as generic or Long? I'll use String to be safe/flexible or Long if auto-inc is implied. Let's assume String/UUID for "Users" or Long. Given "UserID", I'll use String to allow manual setting or UUIDs. If it was "user_id" integer is common. Let's stick to String.

    @Column(name = "username")
    private String username;

    // Users (1) → (n) Order
    // Cascade ALL to ensure deleting user deletes orders
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;
}
