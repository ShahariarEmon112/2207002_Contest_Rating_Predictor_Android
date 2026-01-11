package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for Leaderboard Entry operations
 */
@Dao
public interface LeaderboardEntryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LeaderboardEntryEntity entry);

    @Update
    void update(LeaderboardEntryEntity entry);

    @Delete
    void delete(LeaderboardEntryEntity entry);

    @Query("SELECT * FROM leaderboard_entries WHERE contestId = :contestId ORDER BY rank ASC")
    List<LeaderboardEntryEntity> getEntriesByContest(String contestId);

    @Query("SELECT * FROM leaderboard_entries WHERE contestId = :contestId ORDER BY rank ASC")
    LiveData<List<LeaderboardEntryEntity>> getEntriesByContestLive(String contestId);

    @Query("SELECT * FROM leaderboard_entries WHERE username = :username")
    List<LeaderboardEntryEntity> getEntriesByUser(String username);

    @Query("SELECT * FROM leaderboard_entries WHERE contestId = :contestId AND username = :username")
    LeaderboardEntryEntity getEntry(String contestId, String username);

    @Query("DELETE FROM leaderboard_entries WHERE contestId = :contestId AND username = :username")
    void deleteByContestAndUser(String contestId, String username);

    @Query("DELETE FROM leaderboard_entries WHERE contestId = :contestId")
    void deleteByContest(String contestId);

    @Query("DELETE FROM leaderboard_entries")
    void deleteAll();
}
