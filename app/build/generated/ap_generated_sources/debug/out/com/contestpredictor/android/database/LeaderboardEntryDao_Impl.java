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
public final class LeaderboardEntryDao_Impl implements LeaderboardEntryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LeaderboardEntryEntity> __insertionAdapterOfLeaderboardEntryEntity;

  private final EntityDeletionOrUpdateAdapter<LeaderboardEntryEntity> __deletionAdapterOfLeaderboardEntryEntity;

  private final EntityDeletionOrUpdateAdapter<LeaderboardEntryEntity> __updateAdapterOfLeaderboardEntryEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByContestAndUser;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByContest;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public LeaderboardEntryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLeaderboardEntryEntity = new EntityInsertionAdapter<LeaderboardEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `leaderboard_entries` (`id`,`username`,`contestId`,`rank`,`solveCount`,`totalPenalty`,`totalTime`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardEntryEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getUsername() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUsername());
        }
        if (entity.getContestId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getContestId());
        }
        statement.bindLong(4, entity.getRank());
        statement.bindLong(5, entity.getSolveCount());
        statement.bindLong(6, entity.getTotalPenalty());
        statement.bindLong(7, entity.getTotalTime());
        if (entity.getStatus() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStatus());
        }
      }
    };
    this.__deletionAdapterOfLeaderboardEntryEntity = new EntityDeletionOrUpdateAdapter<LeaderboardEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `leaderboard_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardEntryEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfLeaderboardEntryEntity = new EntityDeletionOrUpdateAdapter<LeaderboardEntryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `leaderboard_entries` SET `id` = ?,`username` = ?,`contestId` = ?,`rank` = ?,`solveCount` = ?,`totalPenalty` = ?,`totalTime` = ?,`status` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardEntryEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getUsername() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUsername());
        }
        if (entity.getContestId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getContestId());
        }
        statement.bindLong(4, entity.getRank());
        statement.bindLong(5, entity.getSolveCount());
        statement.bindLong(6, entity.getTotalPenalty());
        statement.bindLong(7, entity.getTotalTime());
        if (entity.getStatus() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStatus());
        }
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteByContestAndUser = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_entries WHERE contestId = ? AND username = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByContest = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_entries WHERE contestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_entries";
        return _query;
      }
    };
  }

  @Override
  public void insert(final LeaderboardEntryEntity entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLeaderboardEntryEntity.insert(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final LeaderboardEntryEntity entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfLeaderboardEntryEntity.handle(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final LeaderboardEntryEntity entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfLeaderboardEntryEntity.handle(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteByContestAndUser(final String contestId, final String username) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByContestAndUser.acquire();
    int _argIndex = 1;
    if (contestId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, contestId);
    }
    _argIndex = 2;
    if (username == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, username);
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
      __preparedStmtOfDeleteByContestAndUser.release(_stmt);
    }
  }

  @Override
  public void deleteByContest(final String contestId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByContest.acquire();
    int _argIndex = 1;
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
      __preparedStmtOfDeleteByContest.release(_stmt);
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
  public List<LeaderboardEntryEntity> getEntriesByContest(final String contestId) {
    final String _sql = "SELECT * FROM leaderboard_entries WHERE contestId = ? ORDER BY rank ASC";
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
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
      final int _cursorIndexOfSolveCount = CursorUtil.getColumnIndexOrThrow(_cursor, "solveCount");
      final int _cursorIndexOfTotalPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPenalty");
      final int _cursorIndexOfTotalTime = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTime");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final List<LeaderboardEntryEntity> _result = new ArrayList<LeaderboardEntryEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardEntryEntity _item;
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final int _tmpRank;
        _tmpRank = _cursor.getInt(_cursorIndexOfRank);
        final int _tmpSolveCount;
        _tmpSolveCount = _cursor.getInt(_cursorIndexOfSolveCount);
        final int _tmpTotalPenalty;
        _tmpTotalPenalty = _cursor.getInt(_cursorIndexOfTotalPenalty);
        final long _tmpTotalTime;
        _tmpTotalTime = _cursor.getLong(_cursorIndexOfTotalTime);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _item = new LeaderboardEntryEntity(_tmpUsername,_tmpContestId,_tmpRank,_tmpSolveCount,_tmpTotalPenalty,_tmpTotalTime,_tmpStatus);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<LeaderboardEntryEntity>> getEntriesByContestLive(final String contestId) {
    final String _sql = "SELECT * FROM leaderboard_entries WHERE contestId = ? ORDER BY rank ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (contestId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contestId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"leaderboard_entries"}, false, new Callable<List<LeaderboardEntryEntity>>() {
      @Override
      @Nullable
      public List<LeaderboardEntryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
          final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
          final int _cursorIndexOfSolveCount = CursorUtil.getColumnIndexOrThrow(_cursor, "solveCount");
          final int _cursorIndexOfTotalPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPenalty");
          final int _cursorIndexOfTotalTime = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTime");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<LeaderboardEntryEntity> _result = new ArrayList<LeaderboardEntryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LeaderboardEntryEntity _item;
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpContestId;
            if (_cursor.isNull(_cursorIndexOfContestId)) {
              _tmpContestId = null;
            } else {
              _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
            }
            final int _tmpRank;
            _tmpRank = _cursor.getInt(_cursorIndexOfRank);
            final int _tmpSolveCount;
            _tmpSolveCount = _cursor.getInt(_cursorIndexOfSolveCount);
            final int _tmpTotalPenalty;
            _tmpTotalPenalty = _cursor.getInt(_cursorIndexOfTotalPenalty);
            final long _tmpTotalTime;
            _tmpTotalTime = _cursor.getLong(_cursorIndexOfTotalTime);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            _item = new LeaderboardEntryEntity(_tmpUsername,_tmpContestId,_tmpRank,_tmpSolveCount,_tmpTotalPenalty,_tmpTotalTime,_tmpStatus);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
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
  public List<LeaderboardEntryEntity> getEntriesByUser(final String username) {
    final String _sql = "SELECT * FROM leaderboard_entries WHERE username = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (username == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, username);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
      final int _cursorIndexOfSolveCount = CursorUtil.getColumnIndexOrThrow(_cursor, "solveCount");
      final int _cursorIndexOfTotalPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPenalty");
      final int _cursorIndexOfTotalTime = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTime");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final List<LeaderboardEntryEntity> _result = new ArrayList<LeaderboardEntryEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardEntryEntity _item;
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final int _tmpRank;
        _tmpRank = _cursor.getInt(_cursorIndexOfRank);
        final int _tmpSolveCount;
        _tmpSolveCount = _cursor.getInt(_cursorIndexOfSolveCount);
        final int _tmpTotalPenalty;
        _tmpTotalPenalty = _cursor.getInt(_cursorIndexOfTotalPenalty);
        final long _tmpTotalTime;
        _tmpTotalTime = _cursor.getLong(_cursorIndexOfTotalTime);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _item = new LeaderboardEntryEntity(_tmpUsername,_tmpContestId,_tmpRank,_tmpSolveCount,_tmpTotalPenalty,_tmpTotalTime,_tmpStatus);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LeaderboardEntryEntity getEntry(final String contestId, final String username) {
    final String _sql = "SELECT * FROM leaderboard_entries WHERE contestId = ? AND username = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (contestId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contestId);
    }
    _argIndex = 2;
    if (username == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, username);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
      final int _cursorIndexOfSolveCount = CursorUtil.getColumnIndexOrThrow(_cursor, "solveCount");
      final int _cursorIndexOfTotalPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPenalty");
      final int _cursorIndexOfTotalTime = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTime");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final LeaderboardEntryEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final int _tmpRank;
        _tmpRank = _cursor.getInt(_cursorIndexOfRank);
        final int _tmpSolveCount;
        _tmpSolveCount = _cursor.getInt(_cursorIndexOfSolveCount);
        final int _tmpTotalPenalty;
        _tmpTotalPenalty = _cursor.getInt(_cursorIndexOfTotalPenalty);
        final long _tmpTotalTime;
        _tmpTotalTime = _cursor.getLong(_cursorIndexOfTotalTime);
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        _result = new LeaderboardEntryEntity(_tmpUsername,_tmpContestId,_tmpRank,_tmpSolveCount,_tmpTotalPenalty,_tmpTotalTime,_tmpStatus);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
      } else {
        _result = null;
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
