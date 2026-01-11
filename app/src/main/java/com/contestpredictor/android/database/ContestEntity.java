package com.contestpredictor.android.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

/**
 * Contest entity for Room database
 */
@Entity(tableName = "contests")
public class ContestEntity {
    @PrimaryKey
    @NonNull
    private String contestId;
    private String contestName;
    private long dateTime;
    private int duration;
    private boolean isPast;
    private String createdByAdmin;
    private int maxParticipants;
    private boolean registrationOpen;

    public ContestEntity(@NonNull String contestId, String contestName, long dateTime,
                         int duration, boolean isPast, String createdByAdmin, 
                         int maxParticipants, boolean registrationOpen) {
        this.contestId = contestId;
        this.contestName = contestName;
        this.dateTime = dateTime;
        this.duration = duration;
        this.isPast = isPast;
        this.createdByAdmin = createdByAdmin;
        this.maxParticipants = maxParticipants;
        this.registrationOpen = registrationOpen;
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

    public long getDateTime() {
        return dateTime;
    }

    public void setDateTime(long dateTime) {
        this.dateTime = dateTime;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public boolean isPast() {
        return isPast;
    }

    public void setPast(boolean past) {
        isPast = past;
    }

    public String getCreatedByAdmin() {
        return createdByAdmin;
    }

    public void setCreatedByAdmin(String createdByAdmin) {
        this.createdByAdmin = createdByAdmin;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public boolean isRegistrationOpen() {
        return registrationOpen;
    }

    public void setRegistrationOpen(boolean registrationOpen) {
        this.registrationOpen = registrationOpen;
    }
}
