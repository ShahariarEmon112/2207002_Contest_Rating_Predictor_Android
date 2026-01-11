package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for Leaderboard Registration operations
 */
@Dao
public interface LeaderboardRegistrationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LeaderboardRegistrationEntity registration);

    @Delete
    void delete(LeaderboardRegistrationEntity registration);

    @Query("SELECT * FROM leaderboard_registrations WHERE contestId = :contestId")
    List<LeaderboardRegistrationEntity> getRegistrationsByContest(String contestId);

    @Query("SELECT * FROM leaderboard_registrations WHERE username = :username")
    List<LeaderboardRegistrationEntity> getRegistrationsByUser(String username);

    @Query("SELECT * FROM leaderboard_registrations WHERE contestId = :contestId AND username = :username")
    LeaderboardRegistrationEntity getRegistration(String contestId, String username);

    @Query("SELECT COUNT(*) FROM leaderboard_registrations WHERE contestId = :contestId AND username = :username")
    int isUserRegistered(String contestId, String username);

    @Query("SELECT COUNT(*) FROM leaderboard_registrations WHERE contestId = :contestId")
    int getRegistrationCount(String contestId);

    @Query("SELECT username FROM leaderboard_registrations WHERE contestId = :contestId")
    List<String> getRegisteredUsernames(String contestId);

    @Query("DELETE FROM leaderboard_registrations WHERE contestId = :contestId AND username = :username")
    void unregister(String contestId, String username);

    @Query("DELETE FROM leaderboard_registrations WHERE contestId = :contestId")
    void deleteByContest(String contestId);

    @Query("DELETE FROM leaderboard_registrations")
    void deleteAll();
}
