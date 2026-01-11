package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for Contest operations
 */
@Dao
public interface ContestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ContestEntity contest);

    @Update
    void update(ContestEntity contest);

    @Delete
    void delete(ContestEntity contest);

    @Query("SELECT * FROM contests WHERE contestId = :contestId")
    ContestEntity getContestById(String contestId);

    @Query("SELECT * FROM contests ORDER BY dateTime DESC")
    List<ContestEntity> getAllContests();

    @Query("SELECT * FROM contests ORDER BY dateTime DESC")
    LiveData<List<ContestEntity>> getAllContestsLive();

    @Query("SELECT * FROM contests WHERE isPast = 1 ORDER BY dateTime DESC")
    List<ContestEntity> getPastContests();

    @Query("SELECT * FROM contests WHERE isPast = 0 ORDER BY dateTime ASC")
    List<ContestEntity> getUpcomingContests();

    @Query("SELECT * FROM contests WHERE contestName LIKE '%' || :query || '%' OR contestId LIKE '%' || :query || '%'")
    List<ContestEntity> searchContests(String query);

    @Query("SELECT COUNT(*) FROM contests")
    int getContestCount();

    @Query("DELETE FROM contests")
    void deleteAll();
}
