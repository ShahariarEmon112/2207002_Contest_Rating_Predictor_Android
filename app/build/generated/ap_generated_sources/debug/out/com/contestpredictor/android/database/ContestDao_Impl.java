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
public final class ContestDao_Impl implements ContestDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ContestEntity> __insertionAdapterOfContestEntity;

  private final EntityDeletionOrUpdateAdapter<ContestEntity> __deletionAdapterOfContestEntity;

  private final EntityDeletionOrUpdateAdapter<ContestEntity> __updateAdapterOfContestEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public ContestDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfContestEntity = new EntityInsertionAdapter<ContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `contests` (`contestId`,`contestName`,`dateTime`,`duration`,`isPast`,`createdByAdmin`,`maxParticipants`,`registrationOpen`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestEntity entity) {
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
        statement.bindLong(3, entity.getDateTime());
        statement.bindLong(4, entity.getDuration());
        final int _tmp = entity.isPast() ? 1 : 0;
        statement.bindLong(5, _tmp);
        if (entity.getCreatedByAdmin() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCreatedByAdmin());
        }
        statement.bindLong(7, entity.getMaxParticipants());
        final int _tmp_1 = entity.isRegistrationOpen() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
      }
    };
    this.__deletionAdapterOfContestEntity = new EntityDeletionOrUpdateAdapter<ContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `contests` WHERE `contestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestEntity entity) {
        if (entity.getContestId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getContestId());
        }
      }
    };
    this.__updateAdapterOfContestEntity = new EntityDeletionOrUpdateAdapter<ContestEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `contests` SET `contestId` = ?,`contestName` = ?,`dateTime` = ?,`duration` = ?,`isPast` = ?,`createdByAdmin` = ?,`maxParticipants` = ?,`registrationOpen` = ? WHERE `contestId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestEntity entity) {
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
        statement.bindLong(3, entity.getDateTime());
        statement.bindLong(4, entity.getDuration());
        final int _tmp = entity.isPast() ? 1 : 0;
        statement.bindLong(5, _tmp);
        if (entity.getCreatedByAdmin() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCreatedByAdmin());
        }
        statement.bindLong(7, entity.getMaxParticipants());
        final int _tmp_1 = entity.isRegistrationOpen() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        if (entity.getContestId() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getContestId());
        }
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM contests";
        return _query;
      }
    };
  }

  @Override
  public void insert(final ContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfContestEntity.insert(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final ContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfContestEntity.handle(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final ContestEntity contest) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfContestEntity.handle(contest);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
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
  public ContestEntity getContestById(final String contestId) {
    final String _sql = "SELECT * FROM contests WHERE contestId = ?";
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
      final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
      final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
      final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
      final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
      final ContestEntity _result;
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
        final long _tmpDateTime;
        _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
        final int _tmpDuration;
        _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
        final boolean _tmpIsPast;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPast);
        _tmpIsPast = _tmp != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final int _tmpMaxParticipants;
        _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
        final boolean _tmpRegistrationOpen;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
        _tmpRegistrationOpen = _tmp_1 != 0;
        _result = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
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
  public List<ContestEntity> getAllContests() {
    final String _sql = "SELECT * FROM contests ORDER BY dateTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
      final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
      final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
      final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
      final List<ContestEntity> _result = new ArrayList<ContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ContestEntity _item;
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
        final long _tmpDateTime;
        _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
        final int _tmpDuration;
        _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
        final boolean _tmpIsPast;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPast);
        _tmpIsPast = _tmp != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final int _tmpMaxParticipants;
        _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
        final boolean _tmpRegistrationOpen;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
        _tmpRegistrationOpen = _tmp_1 != 0;
        _item = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<ContestEntity>> getAllContestsLive() {
    final String _sql = "SELECT * FROM contests ORDER BY dateTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"contests"}, false, new Callable<List<ContestEntity>>() {
      @Override
      @Nullable
      public List<ContestEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
          final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
          final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
          final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
          final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
          final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
          final List<ContestEntity> _result = new ArrayList<ContestEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContestEntity _item;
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
            final long _tmpDateTime;
            _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
            final int _tmpDuration;
            _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
            final boolean _tmpIsPast;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPast);
            _tmpIsPast = _tmp != 0;
            final String _tmpCreatedByAdmin;
            if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
              _tmpCreatedByAdmin = null;
            } else {
              _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
            }
            final int _tmpMaxParticipants;
            _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
            final boolean _tmpRegistrationOpen;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
            _tmpRegistrationOpen = _tmp_1 != 0;
            _item = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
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
  public List<ContestEntity> getPastContests() {
    final String _sql = "SELECT * FROM contests WHERE isPast = 1 ORDER BY dateTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
      final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
      final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
      final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
      final List<ContestEntity> _result = new ArrayList<ContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ContestEntity _item;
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
        final long _tmpDateTime;
        _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
        final int _tmpDuration;
        _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
        final boolean _tmpIsPast;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPast);
        _tmpIsPast = _tmp != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final int _tmpMaxParticipants;
        _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
        final boolean _tmpRegistrationOpen;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
        _tmpRegistrationOpen = _tmp_1 != 0;
        _item = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<ContestEntity> getUpcomingContests() {
    final String _sql = "SELECT * FROM contests WHERE isPast = 0 ORDER BY dateTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
      final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
      final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
      final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
      final List<ContestEntity> _result = new ArrayList<ContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ContestEntity _item;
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
        final long _tmpDateTime;
        _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
        final int _tmpDuration;
        _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
        final boolean _tmpIsPast;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPast);
        _tmpIsPast = _tmp != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final int _tmpMaxParticipants;
        _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
        final boolean _tmpRegistrationOpen;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
        _tmpRegistrationOpen = _tmp_1 != 0;
        _item = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<ContestEntity> searchContests(final String query) {
    final String _sql = "SELECT * FROM contests WHERE contestName LIKE '%' || ? || '%' OR contestId LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contestId");
      final int _cursorIndexOfContestName = CursorUtil.getColumnIndexOrThrow(_cursor, "contestName");
      final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
      final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
      final int _cursorIndexOfIsPast = CursorUtil.getColumnIndexOrThrow(_cursor, "isPast");
      final int _cursorIndexOfCreatedByAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByAdmin");
      final int _cursorIndexOfMaxParticipants = CursorUtil.getColumnIndexOrThrow(_cursor, "maxParticipants");
      final int _cursorIndexOfRegistrationOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "registrationOpen");
      final List<ContestEntity> _result = new ArrayList<ContestEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ContestEntity _item;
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
        final long _tmpDateTime;
        _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
        final int _tmpDuration;
        _tmpDuration = _cursor.getInt(_cursorIndexOfDuration);
        final boolean _tmpIsPast;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPast);
        _tmpIsPast = _tmp != 0;
        final String _tmpCreatedByAdmin;
        if (_cursor.isNull(_cursorIndexOfCreatedByAdmin)) {
          _tmpCreatedByAdmin = null;
        } else {
          _tmpCreatedByAdmin = _cursor.getString(_cursorIndexOfCreatedByAdmin);
        }
        final int _tmpMaxParticipants;
        _tmpMaxParticipants = _cursor.getInt(_cursorIndexOfMaxParticipants);
        final boolean _tmpRegistrationOpen;
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfRegistrationOpen);
        _tmpRegistrationOpen = _tmp_1 != 0;
        _item = new ContestEntity(_tmpContestId,_tmpContestName,_tmpDateTime,_tmpDuration,_tmpIsPast,_tmpCreatedByAdmin,_tmpMaxParticipants,_tmpRegistrationOpen);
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
    final String _sql = "SELECT COUNT(*) FROM contests";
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
