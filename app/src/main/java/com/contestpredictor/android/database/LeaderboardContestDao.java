package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for Leaderboard Contest operations
 */
@Dao
public interface LeaderboardContestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LeaderboardContestEntity contest);

    @Update
    void update(LeaderboardContestEntity contest);

    @Delete
    void delete(LeaderboardContestEntity contest);

    @Query("SELECT * FROM leaderboard_contests WHERE contestId = :contestId")
    LeaderboardContestEntity getContestById(String contestId);

    @Query("SELECT * FROM leaderboard_contests ORDER BY createdAt DESC")
    List<LeaderboardContestEntity> getAllContests();

    @Query("SELECT * FROM leaderboard_contests ORDER BY createdAt DESC")
    LiveData<List<LeaderboardContestEntity>> getAllContestsLive();

    @Query("SELECT * FROM leaderboard_contests WHERE isActive = 1 ORDER BY createdAt DESC")
    List<LeaderboardContestEntity> getActiveContests();

    @Query("SELECT * FROM leaderboard_contests WHERE standingsFinalized = 1 ORDER BY createdAt DESC")
    List<LeaderboardContestEntity> getFinalizedContests();

    @Query("UPDATE leaderboard_contests SET isActive = :isActive WHERE contestId = :contestId")
    void updateActiveStatus(String contestId, boolean isActive);

    @Query("UPDATE leaderboard_contests SET standingsFinalized = :finalized WHERE contestId = :contestId")
    void updateFinalizedStatus(String contestId, boolean finalized);

    @Query("SELECT COUNT(*) FROM leaderboard_contests")
    int getContestCount();

    @Query("DELETE FROM leaderboard_contests")
    void deleteAll();
}
