package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * Leaderboard Contest entity for Room database
 */
@Entity(tableName = "leaderboard_contests")
public class LeaderboardContestEntity {
    @PrimaryKey
    @NonNull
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

    public LeaderboardContestEntity(@NonNull String contestId, String contestName, String description,
                                    long startDate, long endDate, int maxProblems, boolean isActive,
                                    boolean standingsFinalized, String createdByAdmin, long createdAt) {
        this.contestId = contestId;
        this.contestName = contestName;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxProblems = maxProblems;
        this.isActive = isActive;
        this.standingsFinalized = standingsFinalized;
        this.createdByAdmin = createdByAdmin;
        this.createdAt = createdAt;
    }

    @NonNull
    public String getContestId() {
        return contestId;
    }

    public void setContestId(@NonNull String contestId) {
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
}
