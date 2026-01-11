package com.contestpredictor.android.model;

/**
 * Admin model for managing contests and system administration
 */
public class Admin {
    private String adminId;
    private String username;
    private String password;
    private String fullName;
    private long createdAt;
    private boolean isActive;

    public Admin(String username, String password, String fullName) {
        this.adminId = "ADMIN_" + System.currentTimeMillis();
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.createdAt = System.currentTimeMillis();
        this.isActive = true;
    }

    public Admin(String adminId, String username, String password, String fullName) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.createdAt = System.currentTimeMillis();
        this.isActive = true;
    }

    public Admin(String username, String password) {
        this(username, password, username);
    }

    // Getters and Setters
    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
