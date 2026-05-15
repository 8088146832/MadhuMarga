package com.example.madhumarga.data.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.madhumarga.data.model.ActivityLevel;
import com.example.madhumarga.data.model.Hive;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class HiveDao_Impl implements HiveDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Hive> __insertionAdapterOfHive;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Hive> __deletionAdapterOfHive;

  private final EntityDeletionOrUpdateAdapter<Hive> __updateAdapterOfHive;

  private final SharedSQLiteStatement __preparedStmtOfDeleteHiveById;

  public HiveDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfHive = new EntityInsertionAdapter<Hive>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `hives` (`id`,`name`,`location`,`queenPresent`,`honeyKg`,`activityLevel`,`notes`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @Nullable final Hive entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getLocation() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLocation());
        }
        final int _tmp = entity.getQueenPresent() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindDouble(5, entity.getHoneyKg());
        final String _tmp_1 = __converters.fromActivityLevel(entity.getActivityLevel());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp_1);
        }
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfHive = new EntityDeletionOrUpdateAdapter<Hive>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `hives` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @Nullable final Hive entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfHive = new EntityDeletionOrUpdateAdapter<Hive>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `hives` SET `id` = ?,`name` = ?,`location` = ?,`queenPresent` = ?,`honeyKg` = ?,`activityLevel` = ?,`notes` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @Nullable final Hive entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getLocation() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLocation());
        }
        final int _tmp = entity.getQueenPresent() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindDouble(5, entity.getHoneyKg());
        final String _tmp_1 = __converters.fromActivityLevel(entity.getActivityLevel());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp_1);
        }
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
        statement.bindLong(8, entity.getCreatedAt());
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteHiveById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM hives WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertHive(final Hive hive, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfHive.insertAndReturnId(hive);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteHive(final Hive hive, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfHive.handle(hive);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateHive(final Hive hive, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfHive.handle(hive);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteHiveById(final int hiveId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteHiveById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, hiveId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteHiveById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Hive>> getAllHives() {
    final String _sql = "SELECT * FROM hives ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"hives"}, new Callable<List<Hive>>() {
      @Override
      @NonNull
      public List<Hive> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfQueenPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "queenPresent");
          final int _cursorIndexOfHoneyKg = CursorUtil.getColumnIndexOrThrow(_cursor, "honeyKg");
          final int _cursorIndexOfActivityLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "activityLevel");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Hive> _result = new ArrayList<Hive>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Hive _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final boolean _tmpQueenPresent;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfQueenPresent);
            _tmpQueenPresent = _tmp != 0;
            final double _tmpHoneyKg;
            _tmpHoneyKg = _cursor.getDouble(_cursorIndexOfHoneyKg);
            final ActivityLevel _tmpActivityLevel;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfActivityLevel)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfActivityLevel);
            }
            _tmpActivityLevel = __converters.toActivityLevel(_tmp_1);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Hive(_tmpId,_tmpName,_tmpLocation,_tmpQueenPresent,_tmpHoneyKg,_tmpActivityLevel,_tmpNotes,_tmpCreatedAt);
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
  public Object getHiveById(final int hiveId, final Continuation<? super Hive> $completion) {
    final String _sql = "SELECT * FROM hives WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, hiveId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Hive>() {
      @Override
      @Nullable
      public Hive call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfQueenPresent = CursorUtil.getColumnIndexOrThrow(_cursor, "queenPresent");
          final int _cursorIndexOfHoneyKg = CursorUtil.getColumnIndexOrThrow(_cursor, "honeyKg");
          final int _cursorIndexOfActivityLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "activityLevel");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final Hive _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final boolean _tmpQueenPresent;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfQueenPresent);
            _tmpQueenPresent = _tmp != 0;
            final double _tmpHoneyKg;
            _tmpHoneyKg = _cursor.getDouble(_cursorIndexOfHoneyKg);
            final ActivityLevel _tmpActivityLevel;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfActivityLevel)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfActivityLevel);
            }
            _tmpActivityLevel = __converters.toActivityLevel(_tmp_1);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new Hive(_tmpId,_tmpName,_tmpLocation,_tmpQueenPresent,_tmpHoneyKg,_tmpActivityLevel,_tmpNotes,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
