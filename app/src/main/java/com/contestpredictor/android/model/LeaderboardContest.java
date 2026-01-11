package com.contestpredictor.android.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model for leaderboard contests managed by admins
 * Part of the "KUET Team Formation Contest Leaderboard" system
 */
public class LeaderboardContest {
    private String contestId;
    private String contestName;
    private String description;
    private long startDate;
    private long endDate;
    private int maxProblems;
    private boolean isActive;
    private boolean standingsFinalized;
    private String createdByAdmin;
    private long createdAt;
    private List<String> registeredUsers;
    private int totalParticipants;

    public LeaderboardContest(String contestId, String contestName, String description,
                              long startDate, long endDate, int maxProblems, String createdByAdmin) {
        this.contestId = contestId;
        this.contestName = contestName;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxProblems = maxProblems;
        this.createdByAdmin = createdByAdmin;
        this.createdAt = System.currentTimeMillis();
        this.isActive = true;
        this.standingsFinalized = false;
        this.registeredUsers = new ArrayList<>();
        this.totalParticipants = 0;
    }

    // Getters and Setters
    public String getContestId() {
        return contestId;
    }

    public void setContestId(String contestId) {
        this.contestId = contestId;
    }

    public String getContestName() {
        return contestName;
    }

    public void setContestName(String contestName) {
        this.contestName = contestName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    public int getMaxProblems() {
        return maxProblems;
    }

    public void setMaxProblems(int maxProblems) {
        this.maxProblems = maxProblems;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isStandingsFinalized() {
        return standingsFinalized;
    }

    public void setStandingsFinalized(boolean standingsFinalized) {
        this.standingsFinalized = standingsFinalized;
    }

    public String getCreatedByAdmin() {
        return createdByAdmin;
    }

    public void setCreatedByAdmin(String createdByAdmin) {
        this.createdByAdmin = createdByAdmin;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public List<String> getRegisteredUsers() {
        return registeredUsers;
    }

    public void setRegisteredUsers(List<String> registeredUsers) {
        this.registeredUsers = registeredUsers;
    }

    public int getTotalParticipants() {
        return totalParticipants;
    }

    public void setTotalParticipants(int totalParticipants) {
        this.totalParticipants = totalParticipants;
    }

    public boolean registerUser(String username) {
        if (!registeredUsers.contains(username)) {
            registeredUsers.add(username);
            totalParticipants = registeredUsers.size();
            return true;
        }
        return false;
    }

    public boolean unregisterUser(String username) {
        boolean removed = registeredUsers.remove(username);
        if (removed) {
            totalParticipants = registeredUsers.size();
        }
        return removed;
    }
}
