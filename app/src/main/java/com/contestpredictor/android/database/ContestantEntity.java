package com.contestpredictor.android.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Room entity for storing contestant data offline
 */
@Entity(tableName = "contestants")
public class ContestantEntity {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "handle")
    private String handle;
    
    @ColumnInfo(name = "rating")
    private int rating;
    
    @ColumnInfo(name = "problems_solved")
    private int problemsSolved;
    
    @ColumnInfo(name = "penalty")
    private int penalty;
    
    @ColumnInfo(name = "rank")
    private int rank;
    
    @ColumnInfo(name = "rating_change")
    private int ratingChange;
    
    @ColumnInfo(name = "new_rating")
    private int newRating;
    
    @ColumnInfo(name = "timestamp")
    private long timestamp;
    
    @ColumnInfo(name = "contest_id")
    private String contestId;
    
    // Constructors
    public ContestantEntity() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public ContestantEntity(String handle, int rating, int problemsSolved, int penalty) {
        this.handle = handle;
        this.rating = rating;
        this.problemsSolved = problemsSolved;
        this.penalty = penalty;
        this.timestamp = System.currentTimeMillis();
    }
    
    // Getters and Setters
    public long getId() {
        return id;
    }
    
    public void setId(long id) {
        this.id = id;
    }
    
    public String getHandle() {
        return handle;
    }
    
    public void setHandle(String handle) {
        this.handle = handle;
    }
    
    public int getRating() {
        return rating;
    }
    
    public void setRating(int rating) {
        this.rating = rating;
    }
    
    public int getProblemsSolved() {
        return problemsSolved;
    }
    
    public void setProblemsSolved(int problemsSolved) {
        this.problemsSolved = problemsSolved;
    }
    
    public int getPenalty() {
        return penalty;
    }
    
    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }
    
    public int getRank() {
        return rank;
    }
    
    public void setRank(int rank) {
        this.rank = rank;
    }
    
    public int getRatingChange() {
        return ratingChange;
    }
    
    public void setRatingChange(int ratingChange) {
        this.ratingChange = ratingChange;
    }
    
    public int getNewRating() {
        return newRating;
    }
    
    public void setNewRating(int newRating) {
        this.newRating = newRating;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getContestId() {
        return contestId;
    }
    
    public void setContestId(String contestId) {
        this.contestId = contestId;
    }
}
