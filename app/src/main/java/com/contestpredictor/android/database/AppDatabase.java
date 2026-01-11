package com.contestpredictor.android.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Room Database for offline data storage
 * Includes all entities for users, admins, contests, and leaderboards
 */
@Database(entities = {
        ContestantEntity.class,
        UserEntity.class,
        AdminEntity.class,
        ContestEntity.class,
        LeaderboardContestEntity.class,
        LeaderboardEntryEntity.class,
        LeaderboardRegistrationEntity.class
}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    
    private static final String DATABASE_NAME = "contest_rating_db";
    private static volatile AppDatabase INSTANCE;
    
    // DAOs
    public abstract ContestantDao contestantDao();
    public abstract UserDao userDao();
    public abstract AdminDao adminDao();
    public abstract ContestDao contestDao();
    public abstract LeaderboardContestDao leaderboardContestDao();
    public abstract LeaderboardEntryDao leaderboardEntryDao();
    public abstract LeaderboardRegistrationDao leaderboardRegistrationDao();
    
    /**
     * Singleton pattern to get database instance
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
    
    /**
     * For testing purposes - destroy instance
     */
    public static void destroyInstance() {
        INSTANCE = null;
    }
}
