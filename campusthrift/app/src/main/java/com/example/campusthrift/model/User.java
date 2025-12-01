package com.example.campusthrift.model;

import java.io.Serializable;

/**
 * Model class untuk User.
 * Package sudah disesuaikan ke com.example.campusthrift
 */
public class User implements Serializable {
    private String id;
    private String name;
    private String phoneNumber;
    private Role role; // Role user saat ini

    public enum Role {
        BUYER,
        SELLER
    }

    public User(String id, String name, String phoneNumber, Role role) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}