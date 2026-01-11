package com.contestpredictor.android.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SuppressWarnings({"unchecked", "deprecation"})
public final class LeaderboardRegistrationDao_Impl implements LeaderboardRegistrationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LeaderboardRegistrationEntity> __insertionAdapterOfLeaderboardRegistrationEntity;

  private final EntityDeletionOrUpdateAdapter<LeaderboardRegistrationEntity> __deletionAdapterOfLeaderboardRegistrationEntity;

  private final SharedSQLiteStatement __preparedStmtOfUnregister;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByContest;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public LeaderboardRegistrationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLeaderboardRegistrationEntity = new EntityInsertionAdapter<LeaderboardRegistrationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `leaderboard_registrations` (`id`,`contestId`,`username`,`registeredAt`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardRegistrationEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getContestId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getContestId());
        }
        if (entity.getUsername() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getUsername());
        }
        statement.bindLong(4, entity.getRegisteredAt());
      }
    };
    this.__deletionAdapterOfLeaderboardRegistrationEntity = new EntityDeletionOrUpdateAdapter<LeaderboardRegistrationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `leaderboard_registrations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LeaderboardRegistrationEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__preparedStmtOfUnregister = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_registrations WHERE contestId = ? AND username = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByContest = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_registrations WHERE contestId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM leaderboard_registrations";
        return _query;
      }
    };
  }

  @Override
  public void insert(final LeaderboardRegistrationEntity registration) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLeaderboardRegistrationEntity.insert(registration);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final LeaderboardRegistrationEntity registration) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfLeaderboardRegistrationEntity.handle(registration);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void unregister(final String contestId, final String username) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUnregister.acquire();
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
      __preparedStmtOfUnregister.release(_stmt);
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
  public List<LeaderboardRegistrationEntity> getRegistrationsByContest(final String contestId) {
    final String _sql = "SELECT * FROM leaderboard_registrations WHERE contestId = ?";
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
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
      final List<LeaderboardRegistrationEntity> _result = new ArrayList<LeaderboardRegistrationEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardRegistrationEntity _item;
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final long _tmpRegisteredAt;
        _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
        _item = new LeaderboardRegistrationEntity(_tmpContestId,_tmpUsername,_tmpRegisteredAt);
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
  public List<LeaderboardRegistrationEntity> getRegistrationsByUser(final String username) {
    final String _sql = "SELECT * FROM leaderboard_registrations WHERE username = ?";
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
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
      final List<LeaderboardRegistrationEntity> _result = new ArrayList<LeaderboardRegistrationEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LeaderboardRegistrationEntity _item;
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final long _tmpRegisteredAt;
        _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
        _item = new LeaderboardRegistrationEntity(_tmpContestId,_tmpUsername,_tmpRegisteredAt);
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
  public LeaderboardRegistrationEntity getRegistration(final String contestId,
      final String username) {
    final String _sql = "SELECT * FROM leaderboard_registrations WHERE contestId = ? AND username = ?";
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
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
      final int _cursorIndexOfRegisteredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "registeredAt");
      final LeaderboardRegistrationEntity _result;
      if (_cursor.moveToFirst()) {
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        final String _tmpUsername;
        if (_cursor.isNull(_cursorIndexOfUsername)) {
          _tmpUsername = null;
        } else {
          _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
        }
        final long _tmpRegisteredAt;
        _tmpRegisteredAt = _cursor.getLong(_cursorIndexOfRegisteredAt);
        _result = new LeaderboardRegistrationEntity(_tmpContestId,_tmpUsername,_tmpRegisteredAt);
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

  @Override
  public int isUserRegistered(final String contestId, final String username) {
    final String _sql = "SELECT COUNT(*) FROM leaderboard_registrations WHERE contestId = ? AND username = ?";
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

  @Override
  public int getRegistrationCount(final String contestId) {
    final String _sql = "SELECT COUNT(*) FROM leaderboard_registrations WHERE contestId = ?";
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

  @Override
  public List<String> getRegisteredUsernames(final String contestId) {
    final String _sql = "SELECT username FROM leaderboard_registrations WHERE contestId = ?";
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
      final List<String> _result = new ArrayList<String>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final String _item;
        if (_cursor.isNull(0)) {
          _item = null;
        } else {
          _item = _cursor.getString(0);
        }
        _result.add(_item);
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
