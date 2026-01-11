package com.contestpredictor.android.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

/**
 * DAO for Admin operations
 */
@Dao
public interface AdminDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(AdminEntity admin);

    @Update
    void update(AdminEntity admin);

    @Delete
    void delete(AdminEntity admin);

    @Query("SELECT * FROM admins WHERE username = :username")
    AdminEntity getAdminByUsername(String username);

    @Query("SELECT * FROM admins WHERE username = :username AND password = :password")
    AdminEntity authenticate(String username, String password);

    @Query("SELECT * FROM admins")
    List<AdminEntity> getAllAdmins();

    @Query("SELECT * FROM admins")
    LiveData<List<AdminEntity>> getAllAdminsLive();

    @Query("SELECT COUNT(*) FROM admins")
    int getAdminCount();

    @Query("DELETE FROM admins")
    void deleteAll();
}
