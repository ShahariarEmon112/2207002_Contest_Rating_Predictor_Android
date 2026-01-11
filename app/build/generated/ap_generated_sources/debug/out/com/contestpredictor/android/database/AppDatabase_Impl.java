package com.contestpredictor.android.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ContestantDao _contestantDao;

  private volatile UserDao _userDao;

  private volatile AdminDao _adminDao;

  private volatile ContestDao _contestDao;

  private volatile LeaderboardContestDao _leaderboardContestDao;

  private volatile LeaderboardEntryDao _leaderboardEntryDao;

  private volatile LeaderboardRegistrationDao _leaderboardRegistrationDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `contestants` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `handle` TEXT, `rating` INTEGER NOT NULL, `problems_solved` INTEGER NOT NULL, `penalty` INTEGER NOT NULL, `rank` INTEGER NOT NULL, `rating_change` INTEGER NOT NULL, `new_rating` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `contest_id` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`username` TEXT NOT NULL, `password` TEXT, `currentRating` INTEGER NOT NULL, `contestsParticipated` INTEGER NOT NULL, `fullName` TEXT, `ratingHistory` TEXT, PRIMARY KEY(`username`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `admins` (`adminId` TEXT NOT NULL, `username` TEXT, `password` TEXT, `fullName` TEXT, `createdAt` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, PRIMARY KEY(`adminId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `contests` (`contestId` TEXT NOT NULL, `contestName` TEXT, `dateTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `isPast` INTEGER NOT NULL, `createdByAdmin` TEXT, `maxParticipants` INTEGER NOT NULL, `registrationOpen` INTEGER NOT NULL, PRIMARY KEY(`contestId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `leaderboard_contests` (`contestId` TEXT NOT NULL, `contestName` TEXT, `description` TEXT, `startDate` INTEGER NOT NULL, `endDate` INTEGER NOT NULL, `maxProblems` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `standingsFinalized` INTEGER NOT NULL, `createdByAdmin` TEXT, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`contestId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `leaderboard_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `username` TEXT, `contestId` TEXT, `rank` INTEGER NOT NULL, `solveCount` INTEGER NOT NULL, `totalPenalty` INTEGER NOT NULL, `totalTime` INTEGER NOT NULL, `status` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `leaderboard_registrations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `contestId` TEXT, `username` TEXT, `registeredAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b9a89b82e614ef53fcc67a4561d24c4b')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `contestants`");
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `admins`");
        db.execSQL("DROP TABLE IF EXISTS `contests`");
        db.execSQL("DROP TABLE IF EXISTS `leaderboard_contests`");
        db.execSQL("DROP TABLE IF EXISTS `leaderboard_entries`");
        db.execSQL("DROP TABLE IF EXISTS `leaderboard_registrations`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsContestants = new HashMap<String, TableInfo.Column>(10);
        _columnsContestants.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("handle", new TableInfo.Column("handle", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("rating", new TableInfo.Column("rating", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("problems_solved", new TableInfo.Column("problems_solved", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("penalty", new TableInfo.Column("penalty", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("rank", new TableInfo.Column("rank", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("rating_change", new TableInfo.Column("rating_change", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("new_rating", new TableInfo.Column("new_rating", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContestants.put("contest_id", new TableInfo.Column("contest_id", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysContestants = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesContestants = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoContestants = new TableInfo("contestants", _columnsContestants, _foreignKeysContestants, _indicesContestants);
        final TableInfo _existingContestants = TableInfo.read(db, "contestants");
        if (!_infoContestants.equals(_existingContestants)) {
          return new RoomOpenHelper.ValidationResult(false, "contestants(com.contestpredictor.android.database.ContestantEntity).\n"
                  + " Expected:\n" + _infoContestants + "\n"
                  + " Found:\n" + _existingContestants);
        }
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(6);
        _columnsUsers.put("username", new TableInfo.Column("username", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("password", new TableInfo.Column("password", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("currentRating", new TableInfo.Column("currentRating", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("contestsParticipated", new TableInfo.Column("contestsParticipated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("fullName", new TableInfo.Column("fullName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("ratingHistory", new TableInfo.Column("ratingHistory", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.contestpredictor.android.database.UserEntity).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsAdmins = new HashMap<String, TableInfo.Column>(6);
        _columnsAdmins.put("adminId", new TableInfo.Column("adminId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAdmins.put("username", new TableInfo.Column("username", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAdmins.put("password", new TableInfo.Column("password", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAdmins.put("fullName", new TableInfo.Column("fullName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAdmins.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAdmins.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAdmins = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAdmins = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAdmins = new TableInfo("admins", _columnsAdmins, _foreignKeysAdmins, _indicesAdmins);
        final TableInfo _existingAdmins = TableInfo.read(db, "admins");
        if (!_infoAdmins.equals(_existingAdmins)) {
          return new RoomOpenHelper.ValidationResult(false, "admins(com.contestpredictor.android.database.AdminEntity).\n"
                  + " Expected:\n" + _infoAdmins + "\n"
                  + " Found:\n" + _existingAdmins);
        }
        final HashMap<String, TableInfo.Column> _columnsContests = new HashMap<String, TableInfo.Column>(8);
        _columnsContests.put("contestId", new TableInfo.Column("contestId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("contestName", new TableInfo.Column("contestName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("dateTime", new TableInfo.Column("dateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("isPast", new TableInfo.Column("isPast", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("createdByAdmin", new TableInfo.Column("createdByAdmin", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("maxParticipants", new TableInfo.Column("maxParticipants", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsContests.put("registrationOpen", new TableInfo.Column("registrationOpen", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysContests = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesContests = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoContests = new TableInfo("contests", _columnsContests, _foreignKeysContests, _indicesContests);
        final TableInfo _existingContests = TableInfo.read(db, "contests");
        if (!_infoContests.equals(_existingContests)) {
          return new RoomOpenHelper.ValidationResult(false, "contests(com.contestpredictor.android.database.ContestEntity).\n"
                  + " Expected:\n" + _infoContests + "\n"
                  + " Found:\n" + _existingContests);
        }
        final HashMap<String, TableInfo.Column> _columnsLeaderboardContests = new HashMap<String, TableInfo.Column>(10);
        _columnsLeaderboardContests.put("contestId", new TableInfo.Column("contestId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("contestName", new TableInfo.Column("contestName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("endDate", new TableInfo.Column("endDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("maxProblems", new TableInfo.Column("maxProblems", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("standingsFinalized", new TableInfo.Column("standingsFinalized", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("createdByAdmin", new TableInfo.Column("createdByAdmin", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardContests.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLeaderboardContests = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLeaderboardContests = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLeaderboardContests = new TableInfo("leaderboard_contests", _columnsLeaderboardContests, _foreignKeysLeaderboardContests, _indicesLeaderboardContests);
        final TableInfo _existingLeaderboardContests = TableInfo.read(db, "leaderboard_contests");
        if (!_infoLeaderboardContests.equals(_existingLeaderboardContests)) {
          return new RoomOpenHelper.ValidationResult(false, "leaderboard_contests(com.contestpredictor.android.database.LeaderboardContestEntity).\n"
                  + " Expected:\n" + _infoLeaderboardContests + "\n"
                  + " Found:\n" + _existingLeaderboardContests);
        }
        final HashMap<String, TableInfo.Column> _columnsLeaderboardEntries = new HashMap<String, TableInfo.Column>(8);
        _columnsLeaderboardEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("username", new TableInfo.Column("username", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("contestId", new TableInfo.Column("contestId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("rank", new TableInfo.Column("rank", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("solveCount", new TableInfo.Column("solveCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("totalPenalty", new TableInfo.Column("totalPenalty", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("totalTime", new TableInfo.Column("totalTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardEntries.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLeaderboardEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLeaderboardEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLeaderboardEntries = new TableInfo("leaderboard_entries", _columnsLeaderboardEntries, _foreignKeysLeaderboardEntries, _indicesLeaderboardEntries);
        final TableInfo _existingLeaderboardEntries = TableInfo.read(db, "leaderboard_entries");
        if (!_infoLeaderboardEntries.equals(_existingLeaderboardEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "leaderboard_entries(com.contestpredictor.android.database.LeaderboardEntryEntity).\n"
                  + " Expected:\n" + _infoLeaderboardEntries + "\n"
                  + " Found:\n" + _existingLeaderboardEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsLeaderboardRegistrations = new HashMap<String, TableInfo.Column>(4);
        _columnsLeaderboardRegistrations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardRegistrations.put("contestId", new TableInfo.Column("contestId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardRegistrations.put("username", new TableInfo.Column("username", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeaderboardRegistrations.put("registeredAt", new TableInfo.Column("registeredAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLeaderboardRegistrations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLeaderboardRegistrations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLeaderboardRegistrations = new TableInfo("leaderboard_registrations", _columnsLeaderboardRegistrations, _foreignKeysLeaderboardRegistrations, _indicesLeaderboardRegistrations);
        final TableInfo _existingLeaderboardRegistrations = TableInfo.read(db, "leaderboard_registrations");
        if (!_infoLeaderboardRegistrations.equals(_existingLeaderboardRegistrations)) {
          return new RoomOpenHelper.ValidationResult(false, "leaderboard_registrations(com.contestpredictor.android.database.LeaderboardRegistrationEntity).\n"
                  + " Expected:\n" + _infoLeaderboardRegistrations + "\n"
                  + " Found:\n" + _existingLeaderboardRegistrations);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "b9a89b82e614ef53fcc67a4561d24c4b", "2f4ef2cf47a2fd552f128c2abca3a91c");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "contestants","users","admins","contests","leaderboard_contests","leaderboard_entries","leaderboard_registrations");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `contestants`");
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `admins`");
      _db.execSQL("DELETE FROM `contests`");
      _db.execSQL("DELETE FROM `leaderboard_contests`");
      _db.execSQL("DELETE FROM `leaderboard_entries`");
      _db.execSQL("DELETE FROM `leaderboard_registrations`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ContestantDao.class, ContestantDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AdminDao.class, AdminDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ContestDao.class, ContestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LeaderboardContestDao.class, LeaderboardContestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LeaderboardEntryDao.class, LeaderboardEntryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LeaderboardRegistrationDao.class, LeaderboardRegistrationDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ContestantDao contestantDao() {
    if (_contestantDao != null) {
      return _contestantDao;
    } else {
      synchronized(this) {
        if(_contestantDao == null) {
          _contestantDao = new ContestantDao_Impl(this);
        }
        return _contestantDao;
      }
    }
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public AdminDao adminDao() {
    if (_adminDao != null) {
      return _adminDao;
    } else {
      synchronized(this) {
        if(_adminDao == null) {
          _adminDao = new AdminDao_Impl(this);
        }
        return _adminDao;
      }
    }
  }

  @Override
  public ContestDao contestDao() {
    if (_contestDao != null) {
      return _contestDao;
    } else {
      synchronized(this) {
        if(_contestDao == null) {
          _contestDao = new ContestDao_Impl(this);
        }
        return _contestDao;
      }
    }
  }

  @Override
  public LeaderboardContestDao leaderboardContestDao() {
    if (_leaderboardContestDao != null) {
      return _leaderboardContestDao;
    } else {
      synchronized(this) {
        if(_leaderboardContestDao == null) {
          _leaderboardContestDao = new LeaderboardContestDao_Impl(this);
        }
        return _leaderboardContestDao;
      }
    }
  }

  @Override
  public LeaderboardEntryDao leaderboardEntryDao() {
    if (_leaderboardEntryDao != null) {
      return _leaderboardEntryDao;
    } else {
      synchronized(this) {
        if(_leaderboardEntryDao == null) {
          _leaderboardEntryDao = new LeaderboardEntryDao_Impl(this);
        }
        return _leaderboardEntryDao;
      }
    }
  }

  @Override
  public LeaderboardRegistrationDao leaderboardRegistrationDao() {
    if (_leaderboardRegistrationDao != null) {
      return _leaderboardRegistrationDao;
    } else {
      synchronized(this) {
        if(_leaderboardRegistrationDao == null) {
          _leaderboardRegistrationDao = new LeaderboardRegistrationDao_Impl(this);
        }
        return _leaderboardRegistrationDao;
      }
    }
  }
}
