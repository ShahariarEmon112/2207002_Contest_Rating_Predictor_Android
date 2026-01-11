package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * Leaderboard Entry entity for Room database
 */
@Entity(tableName = "leaderboard_entries")
public class LeaderboardEntryEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String username;
    private String contestId;
    private int rank;
    private int solveCount;
    private int totalPenalty;
    private long totalTime;
    private String status;

    public LeaderboardEntryEntity(String username, String contestId, int rank,
                                  int solveCount, int totalPenalty, long totalTime, String status) {
        this.username = username;
        this.contestId = contestId;
        this.rank = rank;
        this.solveCount = solveCount;
        this.totalPenalty = totalPenalty;
        this.totalTime = totalTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContestId() {
        return contestId;
    }

    public void setContestId(String contestId) {
        this.contestId = contestId;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getSolveCount() {
        return solveCount;
    }

    public void setSolveCount(int solveCount) {
        this.solveCount = solveCount;
    }

    public int getTotalPenalty() {
        return totalPenalty;
    }

    public void setTotalPenalty(int totalPenalty) {
        this.totalPenalty = totalPenalty;
    }

    public long getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
