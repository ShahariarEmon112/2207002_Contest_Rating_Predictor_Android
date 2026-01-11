package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for User operations
 */
@Dao
public interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(UserEntity user);

    @Update
    void update(UserEntity user);

    @Delete
    void delete(UserEntity user);

    @Query("SELECT * FROM users WHERE username = :username")
    UserEntity getUserByUsername(String username);

    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    UserEntity authenticate(String username, String password);

    @Query("SELECT * FROM users")
    List<UserEntity> getAllUsers();

    @Query("SELECT * FROM users")
    LiveData<List<UserEntity>> getAllUsersLive();

    @Query("SELECT COUNT(*) FROM users")
    int getUserCount();

    @Query("DELETE FROM users")
    void deleteAll();
}
