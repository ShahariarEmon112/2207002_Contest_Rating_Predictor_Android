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
public final class ContestantDao_Impl implements ContestantDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ContestantEntity> __insertionAdapterOfContestantEntity;

  private final EntityDeletionOrUpdateAdapter<ContestantEntity> __deletionAdapterOfContestantEntity;

  private final EntityDeletionOrUpdateAdapter<ContestantEntity> __updateAdapterOfContestantEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByContestId;

  public ContestantDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfContestantEntity = new EntityInsertionAdapter<ContestantEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `contestants` (`id`,`handle`,`rating`,`problems_solved`,`penalty`,`rank`,`rating_change`,`new_rating`,`timestamp`,`contest_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestantEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getHandle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getHandle());
        }
        statement.bindLong(3, entity.getRating());
        statement.bindLong(4, entity.getProblemsSolved());
        statement.bindLong(5, entity.getPenalty());
        statement.bindLong(6, entity.getRank());
        statement.bindLong(7, entity.getRatingChange());
        statement.bindLong(8, entity.getNewRating());
        statement.bindLong(9, entity.getTimestamp());
        if (entity.getContestId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getContestId());
        }
      }
    };
    this.__deletionAdapterOfContestantEntity = new EntityDeletionOrUpdateAdapter<ContestantEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `contestants` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestantEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfContestantEntity = new EntityDeletionOrUpdateAdapter<ContestantEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `contestants` SET `id` = ?,`handle` = ?,`rating` = ?,`problems_solved` = ?,`penalty` = ?,`rank` = ?,`rating_change` = ?,`new_rating` = ?,`timestamp` = ?,`contest_id` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ContestantEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getHandle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getHandle());
        }
        statement.bindLong(3, entity.getRating());
        statement.bindLong(4, entity.getProblemsSolved());
        statement.bindLong(5, entity.getPenalty());
        statement.bindLong(6, entity.getRank());
        statement.bindLong(7, entity.getRatingChange());
        statement.bindLong(8, entity.getNewRating());
        statement.bindLong(9, entity.getTimestamp());
        if (entity.getContestId() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getContestId());
        }
        statement.bindLong(11, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM contestants";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByContestId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM contestants WHERE contest_id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final ContestantEntity contestant) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfContestantEntity.insertAndReturnId(contestant);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAll(final List<ContestantEntity> contestants) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfContestantEntity.insert(contestants);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final ContestantEntity contestant) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfContestantEntity.handle(contestant);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final ContestantEntity contestant) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfContestantEntity.handle(contestant);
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
  public void deleteByContestId(final String contestId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByContestId.acquire();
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
      __preparedStmtOfDeleteByContestId.release(_stmt);
    }
  }

  @Override
  public LiveData<List<ContestantEntity>> getAllContestants() {
    final String _sql = "SELECT * FROM contestants ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"contestants"}, false, new Callable<List<ContestantEntity>>() {
      @Override
      @Nullable
      public List<ContestantEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHandle = CursorUtil.getColumnIndexOrThrow(_cursor, "handle");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfProblemsSolved = CursorUtil.getColumnIndexOrThrow(_cursor, "problems_solved");
          final int _cursorIndexOfPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "penalty");
          final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
          final int _cursorIndexOfRatingChange = CursorUtil.getColumnIndexOrThrow(_cursor, "rating_change");
          final int _cursorIndexOfNewRating = CursorUtil.getColumnIndexOrThrow(_cursor, "new_rating");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contest_id");
          final List<ContestantEntity> _result = new ArrayList<ContestantEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContestantEntity _item;
            _item = new ContestantEntity();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpHandle;
            if (_cursor.isNull(_cursorIndexOfHandle)) {
              _tmpHandle = null;
            } else {
              _tmpHandle = _cursor.getString(_cursorIndexOfHandle);
            }
            _item.setHandle(_tmpHandle);
            final int _tmpRating;
            _tmpRating = _cursor.getInt(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpProblemsSolved;
            _tmpProblemsSolved = _cursor.getInt(_cursorIndexOfProblemsSolved);
            _item.setProblemsSolved(_tmpProblemsSolved);
            final int _tmpPenalty;
            _tmpPenalty = _cursor.getInt(_cursorIndexOfPenalty);
            _item.setPenalty(_tmpPenalty);
            final int _tmpRank;
            _tmpRank = _cursor.getInt(_cursorIndexOfRank);
            _item.setRank(_tmpRank);
            final int _tmpRatingChange;
            _tmpRatingChange = _cursor.getInt(_cursorIndexOfRatingChange);
            _item.setRatingChange(_tmpRatingChange);
            final int _tmpNewRating;
            _tmpNewRating = _cursor.getInt(_cursorIndexOfNewRating);
            _item.setNewRating(_tmpNewRating);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item.setTimestamp(_tmpTimestamp);
            final String _tmpContestId;
            if (_cursor.isNull(_cursorIndexOfContestId)) {
              _tmpContestId = null;
            } else {
              _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
            }
            _item.setContestId(_tmpContestId);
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
  public LiveData<List<ContestantEntity>> getContestantsByContestId(final String contestId) {
    final String _sql = "SELECT * FROM contestants WHERE contest_id = ? ORDER BY rank ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (contestId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, contestId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"contestants"}, false, new Callable<List<ContestantEntity>>() {
      @Override
      @Nullable
      public List<ContestantEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfHandle = CursorUtil.getColumnIndexOrThrow(_cursor, "handle");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfProblemsSolved = CursorUtil.getColumnIndexOrThrow(_cursor, "problems_solved");
          final int _cursorIndexOfPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "penalty");
          final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
          final int _cursorIndexOfRatingChange = CursorUtil.getColumnIndexOrThrow(_cursor, "rating_change");
          final int _cursorIndexOfNewRating = CursorUtil.getColumnIndexOrThrow(_cursor, "new_rating");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contest_id");
          final List<ContestantEntity> _result = new ArrayList<ContestantEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContestantEntity _item;
            _item = new ContestantEntity();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpHandle;
            if (_cursor.isNull(_cursorIndexOfHandle)) {
              _tmpHandle = null;
            } else {
              _tmpHandle = _cursor.getString(_cursorIndexOfHandle);
            }
            _item.setHandle(_tmpHandle);
            final int _tmpRating;
            _tmpRating = _cursor.getInt(_cursorIndexOfRating);
            _item.setRating(_tmpRating);
            final int _tmpProblemsSolved;
            _tmpProblemsSolved = _cursor.getInt(_cursorIndexOfProblemsSolved);
            _item.setProblemsSolved(_tmpProblemsSolved);
            final int _tmpPenalty;
            _tmpPenalty = _cursor.getInt(_cursorIndexOfPenalty);
            _item.setPenalty(_tmpPenalty);
            final int _tmpRank;
            _tmpRank = _cursor.getInt(_cursorIndexOfRank);
            _item.setRank(_tmpRank);
            final int _tmpRatingChange;
            _tmpRatingChange = _cursor.getInt(_cursorIndexOfRatingChange);
            _item.setRatingChange(_tmpRatingChange);
            final int _tmpNewRating;
            _tmpNewRating = _cursor.getInt(_cursorIndexOfNewRating);
            _item.setNewRating(_tmpNewRating);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item.setTimestamp(_tmpTimestamp);
            final String _tmpContestId;
            if (_cursor.isNull(_cursorIndexOfContestId)) {
              _tmpContestId = null;
            } else {
              _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
            }
            _item.setContestId(_tmpContestId);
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
  public ContestantEntity getContestantByHandle(final String handle) {
    final String _sql = "SELECT * FROM contestants WHERE handle = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (handle == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, handle);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfHandle = CursorUtil.getColumnIndexOrThrow(_cursor, "handle");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfProblemsSolved = CursorUtil.getColumnIndexOrThrow(_cursor, "problems_solved");
      final int _cursorIndexOfPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "penalty");
      final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
      final int _cursorIndexOfRatingChange = CursorUtil.getColumnIndexOrThrow(_cursor, "rating_change");
      final int _cursorIndexOfNewRating = CursorUtil.getColumnIndexOrThrow(_cursor, "new_rating");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contest_id");
      final ContestantEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new ContestantEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpHandle;
        if (_cursor.isNull(_cursorIndexOfHandle)) {
          _tmpHandle = null;
        } else {
          _tmpHandle = _cursor.getString(_cursorIndexOfHandle);
        }
        _result.setHandle(_tmpHandle);
        final int _tmpRating;
        _tmpRating = _cursor.getInt(_cursorIndexOfRating);
        _result.setRating(_tmpRating);
        final int _tmpProblemsSolved;
        _tmpProblemsSolved = _cursor.getInt(_cursorIndexOfProblemsSolved);
        _result.setProblemsSolved(_tmpProblemsSolved);
        final int _tmpPenalty;
        _tmpPenalty = _cursor.getInt(_cursorIndexOfPenalty);
        _result.setPenalty(_tmpPenalty);
        final int _tmpRank;
        _tmpRank = _cursor.getInt(_cursorIndexOfRank);
        _result.setRank(_tmpRank);
        final int _tmpRatingChange;
        _tmpRatingChange = _cursor.getInt(_cursorIndexOfRatingChange);
        _result.setRatingChange(_tmpRatingChange);
        final int _tmpNewRating;
        _tmpNewRating = _cursor.getInt(_cursorIndexOfNewRating);
        _result.setNewRating(_tmpNewRating);
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _result.setTimestamp(_tmpTimestamp);
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        _result.setContestId(_tmpContestId);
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
  public List<ContestantEntity> getContestantsSinceTimestamp(final long timestamp) {
    final String _sql = "SELECT * FROM contestants WHERE timestamp > ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, timestamp);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfHandle = CursorUtil.getColumnIndexOrThrow(_cursor, "handle");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfProblemsSolved = CursorUtil.getColumnIndexOrThrow(_cursor, "problems_solved");
      final int _cursorIndexOfPenalty = CursorUtil.getColumnIndexOrThrow(_cursor, "penalty");
      final int _cursorIndexOfRank = CursorUtil.getColumnIndexOrThrow(_cursor, "rank");
      final int _cursorIndexOfRatingChange = CursorUtil.getColumnIndexOrThrow(_cursor, "rating_change");
      final int _cursorIndexOfNewRating = CursorUtil.getColumnIndexOrThrow(_cursor, "new_rating");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final int _cursorIndexOfContestId = CursorUtil.getColumnIndexOrThrow(_cursor, "contest_id");
      final List<ContestantEntity> _result = new ArrayList<ContestantEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ContestantEntity _item;
        _item = new ContestantEntity();
        final long _tmpId;
        _tmpId = _cursor.getLong(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpHandle;
        if (_cursor.isNull(_cursorIndexOfHandle)) {
          _tmpHandle = null;
        } else {
          _tmpHandle = _cursor.getString(_cursorIndexOfHandle);
        }
        _item.setHandle(_tmpHandle);
        final int _tmpRating;
        _tmpRating = _cursor.getInt(_cursorIndexOfRating);
        _item.setRating(_tmpRating);
        final int _tmpProblemsSolved;
        _tmpProblemsSolved = _cursor.getInt(_cursorIndexOfProblemsSolved);
        _item.setProblemsSolved(_tmpProblemsSolved);
        final int _tmpPenalty;
        _tmpPenalty = _cursor.getInt(_cursorIndexOfPenalty);
        _item.setPenalty(_tmpPenalty);
        final int _tmpRank;
        _tmpRank = _cursor.getInt(_cursorIndexOfRank);
        _item.setRank(_tmpRank);
        final int _tmpRatingChange;
        _tmpRatingChange = _cursor.getInt(_cursorIndexOfRatingChange);
        _item.setRatingChange(_tmpRatingChange);
        final int _tmpNewRating;
        _tmpNewRating = _cursor.getInt(_cursorIndexOfNewRating);
        _item.setNewRating(_tmpNewRating);
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        _item.setTimestamp(_tmpTimestamp);
        final String _tmpContestId;
        if (_cursor.isNull(_cursorIndexOfContestId)) {
          _tmpContestId = null;
        } else {
          _tmpContestId = _cursor.getString(_cursorIndexOfContestId);
        }
        _item.setContestId(_tmpContestId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getContestantCount() {
    final String _sql = "SELECT COUNT(*) FROM contestants";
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
