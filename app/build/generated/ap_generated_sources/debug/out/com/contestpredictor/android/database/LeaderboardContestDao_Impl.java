package com.contestpredictor.android.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class LeaderboardContestDao_Impl implements LeaderboardContestDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LeaderboardContestEntity> __insertionAdapterOfLeaderboardContestEntity;

  private final EntityDeletionOrUpdateAdapter<LeaderboardContestEntity> __deletionAdapterOfLeaderboardContestEntity;

  private final EntityDeletionOrUpdateAdapter<LeaderboardContestEntity> __updateAdapterOfLeaderboardContestEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateActiveStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateFinalizedStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public LeaderboardContestDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLeaderboardContestEntity = new EntityInsertionAdapter<LeaderboardContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `leaderboard_contests` (`contestId`,`contestName`,`description`,`startDate`,`endDate`,`maxProblems`,`isActive`,`standingsFinalized`,`createdByAdmin`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardContestEntity entity) {
        if (entity.getContestId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getContestId());
        }
        if (entity.getContestName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getContestName());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescription());
        }
        statement.bindLong(4, entity.getStartDate());
        statement.bindLong(5, entity.getEndDate());
        statement.bindLong(6, entity.getMaxProblems());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isStandingsFinalized() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        if (entity.getCreatedByAdmin() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCreatedByAdmin());
        }
        statement.bindLong(10, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfLeaderboardContestEntity = new EntityDeletionOrUpdateAdapter<LeaderboardContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `leaderboard_contests` WHERE `contestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardContestEntity entity) {
        if (entity.getContestId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getContestId());
        }
      }
    };
    this.__updateAdapterOfLeaderboardContestEntity = new EntityDeletionOrUpdateAdapter<LeaderboardContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `leaderboard_contests` SET `contestId` = ?,`contestName` = ?,`description` = ?,`startDate` = ?,`endDate` = ?,`maxProblems` = ?,`isActive` = ?,`standingsFinalized` = ?,`createdByAdmin` = ?,`createdAt` = ? WHERE `contestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardContestEntity entity) {
        if (entity.getContestId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getContestId());
        }
        if (entity.getContestName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getContestName());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getDescription());
        }
        statement.bindLong(4, entity.getStartDate());
        statement.bindLong(5, entity.getEndDate());
        statement.bindLong(6, entity.getMaxProblems());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isStandingsFinalized() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        if (entity.getCreatedByAdmin() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCreatedByAdmin());
        }
        statement.bindLong(10, entity.getCreatedAt());
        if (entity.getContestId() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getContestId());
        }
      }
    };
    this.__preparedStmtOfUpdateActiveStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE leaderboard_contests SET isActive = ? WHERE contestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateFinalizedStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE leaderboard_contests SET standingsFinalized = ? WHERE contestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_contests";
        return _query;
      }
    };
  }

  @Override
  public void insert(final LeaderboardContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLeaderboardContestEntity.insert(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final LeaderboardContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfLeaderboardContestEntity.handle(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final LeaderboardContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfLeaderboardContestEntity.handle(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateActiveStatus(final String contestId, final boolean isActive) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateActiveStatus.acquire();
    int _argIndex = 1;
    final int _tmp = isActive ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    if (contestId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, contestId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateActiveStatus.release(_stmt);
    }
  }

  @Override
  public void updateFinalizedStatus(final String contestId, final boolean finalized) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateFinalizedStatus.acquire();
    int _argIndex = 1;
    final int _tmp = finalized ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    if (contestId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, contestId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateFinalizedStatus.release(_stmt);
    }
  }

  @Override
  public void deleteAll() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteAll.release(_stmt);
    }
  }

  @Override
  public LeaderboardContestEntity getContestById(final String contestId) {
    final String _sql = "SELECT * FROM leaderboard_contests WHERE contestId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (contestId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contestId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
      final int _cursorIndexOfMaxProblems = CursorUtil.getColumnIndexOrThrow(_cursor, "maxProblems");
      final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
      final int _cursorIndexOfStandingsFinalized = CursorUtil.getColumnIndexOrThrow(_cursor, "standingsFinalized");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final LeaderboardContestEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpContestName;
        if (_cursor.isNull(_cursorIndexOfContestName)) {
          _tmpContestName = null;
        } else {
          _tmpContestName = _cursor.getString(_cursorIndexOfContestName);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        final int _tmpMaxProblems;
        _tmpMaxProblems = _cursor.getInt(_cursorIndexOfMaxProblems);
        final boolean _tmpIsActive;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsActive);
        _tmpIsActive = _tmp != 0;
        final boolean _tmpStandingsFinalized;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfStandingsFinalized);
        _tmpStandingsFinalized = _tmp_1 != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _result = new LeaderboardContestEntity(_tmpContestId,_tmpContestName,_tmpDescription,_tmpStartDate,_tmpEndDate,_tmpMaxProblems,_tmpIsActive,_tmpStandingsFinalized,_tmpCreatedByAdmin,_tmpCreatedAt);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<LeaderboardContestEntity> getAllContests() {
    final String _sql = "SELECT * FROM leaderboard_contests ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
      final int _cursorIndexOfMaxProblems = CursorUtil.getColumnIndexOrThrow(_cursor, "maxProblems");
      final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
      final int _cursorIndexOfStandingsFinalized = CursorUtil.getColumnIndexOrThrow(_cursor, "standingsFinalized");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<LeaderboardContestEntity> _result = new ArrayList<LeaderboardContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardContestEntity _item;
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpContestName;
        if (_cursor.isNull(_cursorIndexOfContestName)) {
          _tmpContestName = null;
        } else {
          _tmpContestName = _cursor.getString(_cursorIndexOfContestName);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        final int _tmpMaxProblems;
        _tmpMaxProblems = _cursor.getInt(_cursorIndexOfMaxProblems);
        final boolean _tmpIsActive;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsActive);
        _tmpIsActive = _tmp != 0;
        final boolean _tmpStandingsFinalized;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfStandingsFinalized);
        _tmpStandingsFinalized = _tmp_1 != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new LeaderboardContestEntity(_tmpContestId,_tmpContestName,_tmpDescription,_tmpStartDate,_tmpEndDate,_tmpMaxProblems,_tmpIsActive,_tmpStandingsFinalized,_tmpCreatedByAdmin,_tmpCreatedAt);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<LeaderboardContestEntity>> getAllContestsLive() {
    final String _sql = "SELECT * FROM leaderboard_contests ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"leaderboard_contests"}, false, new Callable<List<LeaderboardContestEntity>>() {
      @Override
      @Nullable
      public List<LeaderboardContestEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
          final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfMaxProblems = CursorUtil.getColumnIndexOrThrow(_cursor, "maxProblems");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfStandingsFinalized = CursorUtil.getColumnIndexOrThrow(_cursor, "standingsFinalized");
          final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<LeaderboardContestEntity> _result = new ArrayList<LeaderboardContestEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LeaderboardContestEntity _item;
            final String _tmpContestId;
            if (_cursor.isNull(_cursorIndexOfContestId)) {
              _tmpContestId = null;
            } else {
              _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
            }
            final String _tmpContestName;
            if (_cursor.isNull(_cursorIndexOfContestName)) {
              _tmpContestName = null;
            } else {
              _tmpContestName = _cursor.getString(_cursorIndexOfContestName);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            final int _tmpMaxProblems;
            _tmpMaxProblems = _cursor.getInt(_cursorIndexOfMaxProblems);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final boolean _tmpStandingsFinalized;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStandingsFinalized);
            _tmpStandingsFinalized = _tmp_1 != 0;
            final String _tmpCreatedByAdmin;
            if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
              _tmpCreatedByAdmin = null;
            } else {
              _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new LeaderboardContestEntity(_tmpContestId,_tmpContestName,_tmpDescription,_tmpStartDate,_tmpEndDate,_tmpMaxProblems,_tmpIsActive,_tmpStandingsFinalized,_tmpCreatedByAdmin,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<LeaderboardContestEntity> getActiveContests() {
    final String _sql = "SELECT * FROM leaderboard_contests WHERE isActive = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
      final int _cursorIndexOfMaxProblems = CursorUtil.getColumnIndexOrThrow(_cursor, "maxProblems");
      final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
      final int _cursorIndexOfStandingsFinalized = CursorUtil.getColumnIndexOrThrow(_cursor, "standingsFinalized");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<LeaderboardContestEntity> _result = new ArrayList<LeaderboardContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardContestEntity _item;
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpContestName;
        if (_cursor.isNull(_cursorIndexOfContestName)) {
          _tmpContestName = null;
        } else {
          _tmpContestName = _cursor.getString(_cursorIndexOfContestName);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        final int _tmpMaxProblems;
        _tmpMaxProblems = _cursor.getInt(_cursorIndexOfMaxProblems);
        final boolean _tmpIsActive;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsActive);
        _tmpIsActive = _tmp != 0;
        final boolean _tmpStandingsFinalized;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfStandingsFinalized);
        _tmpStandingsFinalized = _tmp_1 != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new LeaderboardContestEntity(_tmpContestId,_tmpContestName,_tmpDescription,_tmpStartDate,_tmpEndDate,_tmpMaxProblems,_tmpIsActive,_tmpStandingsFinalized,_tmpCreatedByAdmin,_tmpCreatedAt);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<LeaderboardContestEntity> getFinalizedContests() {
    final String _sql = "SELECT * FROM leaderboard_contests WHERE standingsFinalized = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
      final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
      final int _cursorIndexOfMaxProblems = CursorUtil.getColumnIndexOrThrow(_cursor, "maxProblems");
      final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
      final int _cursorIndexOfStandingsFinalized = CursorUtil.getColumnIndexOrThrow(_cursor, "standingsFinalized");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final List<LeaderboardContestEntity> _result = new ArrayList<LeaderboardContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardContestEntity _item;
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpContestName;
        if (_cursor.isNull(_cursorIndexOfContestName)) {
          _tmpContestName = null;
        } else {
          _tmpContestName = _cursor.getString(_cursorIndexOfContestName);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final long _tmpStartDate;
        _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
        final long _tmpEndDate;
        _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
        final int _tmpMaxProblems;
        _tmpMaxProblems = _cursor.getInt(_cursorIndexOfMaxProblems);
        final boolean _tmpIsActive;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsActive);
        _tmpIsActive = _tmp != 0;
        final boolean _tmpStandingsFinalized;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfStandingsFinalized);
        _tmpStandingsFinalized = _tmp_1 != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final long _tmpCreatedAt;
        _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
        _item = new LeaderboardContestEntity(_tmpContestId,_tmpContestName,_tmpDescription,_tmpStartDate,_tmpEndDate,_tmpMaxProblems,_tmpIsActive,_tmpStandingsFinalized,_tmpCreatedByAdmin,_tmpCreatedAt);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getContestCount() {
    final String _sql = "SELECT COUNT(*) FROM leaderboard_contests";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
