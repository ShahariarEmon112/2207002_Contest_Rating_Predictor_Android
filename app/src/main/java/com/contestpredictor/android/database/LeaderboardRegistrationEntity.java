package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * Leaderboard Registration entity for Room database
 */
@Entity(tableName = "leaderboard_registrations")
public class LeaderboardRegistrationEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String contestId;
    private String username;
    private long registeredAt;

    public LeaderboardRegistrationEntity(String contestId, String username, long registeredAt) {
        this.contestId = contestId;
        this.username = username;
        this.registeredAt = registeredAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContestId() {
        return contestId;
    }

    public void setContestId(String contestId) {
        this.contestId = contestId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(long registeredAt) {
        this.registeredAt = registeredAt;
    }
}
