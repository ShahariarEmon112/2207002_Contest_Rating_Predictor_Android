package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * Admin entity for Room database
 */
@Entity(tableName = "admins")
public class AdminEntity {
    @PrimaryKey
    @NonNull
    private String adminId;
    private String username;
    private String password;
    private String fullName;
    private long createdAt;
    private boolean isActive;

    public AdminEntity(@NonNull String adminId, String username, String password, 
                       String fullName, long createdAt, boolean isActive) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.createdAt = createdAt;
        this.isActive = isActive;
    }

    @NonNull
    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(@NonNull String adminId) {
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
