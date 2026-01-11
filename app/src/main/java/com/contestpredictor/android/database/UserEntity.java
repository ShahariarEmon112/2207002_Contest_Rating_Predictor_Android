package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * User entity for Room database
 */
@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey
    @NonNull
    private String username;
    private String password;
    private int currentRating;
    private int contestsParticipated;
    private String fullName;
    private String ratingHistory; // JSON string of rating history

    public UserEntity(@NonNull String username, String password, int currentRating, 
                      int contestsParticipated, String fullName) {
        this.username = username;
        this.password = password;
        this.currentRating = currentRating;
        this.contestsParticipated = contestsParticipated;
        this.fullName = fullName;
        this.ratingHistory = "[" + currentRating + "]";
    }

    @NonNull
    public String getUsername() {
        return username;
    }

    public void setUsername(@NonNull String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getCurrentRating() {
        return currentRating;
    }

    public void setCurrentRating(int currentRating) {
        this.currentRating = currentRating;
    }

    public int getContestsParticipated() {
        return contestsParticipated;
    }

    public void setContestsParticipated(int contestsParticipated) {
        this.contestsParticipated = contestsParticipated;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRatingHistory() {
        return ratingHistory;
    }

    public void setRatingHistory(String ratingHistory) {
        this.ratingHistory = ratingHistory;
    }
}
