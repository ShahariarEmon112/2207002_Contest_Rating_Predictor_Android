package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

/**
 * Data Access Object for contestant operations
 */
@Dao
public interface ContestantDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(ContestantEntity contestant);
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ContestantEntity> contestants);
    
    @Update
    void update(ContestantEntity contestant);
    
    @Delete
    void delete(ContestantEntity contestant);
    
    @Query("SELECT * FROM contestants ORDER BY timestamp DESC")
    LiveData<List<ContestantEntity>> getAllContestants();
    
    @Query("SELECT * FROM contestants WHERE contest_id = :contestId ORDER BY rank ASC")
    LiveData<List<ContestantEntity>> getContestantsByContestId(String contestId);
    
    @Query("SELECT * FROM contestants WHERE handle = :handle LIMIT 1")
    ContestantEntity getContestantByHandle(String handle);
    
    @Query("DELETE FROM contestants")
    void deleteAll();
    
    @Query("DELETE FROM contestants WHERE contest_id = :contestId")
    void deleteByContestId(String contestId);
    
    @Query("SELECT * FROM contestants WHERE timestamp > :timestamp ORDER BY timestamp DESC")
    List<ContestantEntity> getContestantsSinceTimestamp(long timestamp);
    
    @Query("SELECT COUNT(*) FROM contestants")
    int getContestantCount();
}
