package com.contestpredictor.android.model;

import java.util.ArrayList;
import java.util.List;

/**
 * User model for authentication and profile management
 */
public class User {
    private String username;
    private String password;
    private int currentRating;
    private int contestsParticipated;
    private String fullName;
    private List<Integer> ratingHistory;

    public User(String username, String password, int currentRating, int contestsParticipated, String fullName) {
        this.username = username;
        this.password = password;
        this.currentRating = currentRating;
        this.contestsParticipated = contestsParticipated;
        this.fullName = fullName;
        this.ratingHistory = new ArrayList<>();
        this.ratingHistory.add(currentRating);
    }

    // Getters and Setters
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

    public List<Integer> getRatingHistory() {
        return ratingHistory;
    }

    public void setRatingHistory(List<Integer> ratingHistory) {
        this.ratingHistory = ratingHistory;
    }

    public void addRatingToHistory(int rating) {
        this.ratingHistory.add(rating);
        this.currentRating = rating;
    }

    public int getMaxRating() {
        return ratingHistory.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(currentRating);
    }

    /**
     * Get rating color name based on rating value
     */
    public static String getRatingColorName(int rating) {
        if (rating < 400) return "Gray";
        else if (rating < 800) return "Brown";
        else if (rating < 1200) return "Green";
        else if (rating < 1600) return "Cyan";
        else if (rating < 2000) return "Blue";
        else if (rating < 2400) return "Yellow";
        else if (rating < 2800) return "Orange";
        else return "Red";
    }

    /**
     * Get rating color hex based on rating value
     */
    public static String getRatingColorHex(int rating) {
        if (rating < 400) return "#9CA3AF"; // Gray
        else if (rating < 800) return "#92400E"; // Brown
        else if (rating < 1200) return "#10B981"; // Green
        else if (rating < 1600) return "#06B6D4"; // Cyan
        else if (rating < 2000) return "#3B82F6"; // Blue
        else if (rating < 2400) return "#FBBF24"; // Yellow
        else if (rating < 2800) return "#F97316"; // Orange
        else return "#EF4444"; // Red
    }
}
