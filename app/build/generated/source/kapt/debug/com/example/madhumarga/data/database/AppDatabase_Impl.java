package com.example.madhumarga.data.database;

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
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile HiveDao _hiveDao;

  private volatile HoneyRecordDao _honeyRecordDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `hives` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `location` TEXT NOT NULL, `queenPresent` INTEGER NOT NULL, `honeyKg` REAL NOT NULL, `activityLevel` TEXT NOT NULL, `notes` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `honey_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `hiveId` INTEGER NOT NULL, `amountKg` REAL NOT NULL, `recordedAt` INTEGER NOT NULL, `note` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '597760b647c45049e27fdfa9244dfec5')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `hives`");
        db.execSQL("DROP TABLE IF EXISTS `honey_records`");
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
        final HashMap<String, TableInfo.Column> _columnsHives = new HashMap<String, TableInfo.Column>(8);
        _columnsHives.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("location", new TableInfo.Column("location", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("queenPresent", new TableInfo.Column("queenPresent", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("honeyKg", new TableInfo.Column("honeyKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("activityLevel", new TableInfo.Column("activityLevel", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHives.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysHives = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesHives = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoHives = new TableInfo("hives", _columnsHives, _foreignKeysHives, _indicesHives);
        final TableInfo _existingHives = TableInfo.read(db, "hives");
        if (!_infoHives.equals(_existingHives)) {
          return new RoomOpenHelper.ValidationResult(false, "hives(com.example.madhumarga.data.model.Hive).\n"
                  + " Expected:\n" + _infoHives + "\n"
                  + " Found:\n" + _existingHives);
        }
        final HashMap<String, TableInfo.Column> _columnsHoneyRecords = new HashMap<String, TableInfo.Column>(5);
        _columnsHoneyRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHoneyRecords.put("hiveId", new TableInfo.Column("hiveId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHoneyRecords.put("amountKg", new TableInfo.Column("amountKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHoneyRecords.put("recordedAt", new TableInfo.Column("recordedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHoneyRecords.put("note", new TableInfo.Column("note", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysHoneyRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesHoneyRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoHoneyRecords = new TableInfo("honey_records", _columnsHoneyRecords, _foreignKeysHoneyRecords, _indicesHoneyRecords);
        final TableInfo _existingHoneyRecords = TableInfo.read(db, "honey_records");
        if (!_infoHoneyRecords.equals(_existingHoneyRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "honey_records(com.example.madhumarga.data.model.HoneyRecord).\n"
                  + " Expected:\n" + _infoHoneyRecords + "\n"
                  + " Found:\n" + _existingHoneyRecords);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "597760b647c45049e27fdfa9244dfec5", "689bbc540c66cf8928d27740f39b10af");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "hives","honey_records");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `hives`");
      _db.execSQL("DELETE FROM `honey_records`");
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
    _typeConvertersMap.put(HiveDao.class, HiveDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(HoneyRecordDao.class, HoneyRecordDao_Impl.getRequiredConverters());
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
  public HiveDao hiveDao() {
    if (_hiveDao != null) {
      return _hiveDao;
    } else {
      synchronized(this) {
        if(_hiveDao == null) {
          _hiveDao = new HiveDao_Impl(this);
        }
        return _hiveDao;
      }
    }
  }

  @Override
  public HoneyRecordDao honeyRecordDao() {
    if (_honeyRecordDao != null) {
      return _honeyRecordDao;
    } else {
      synchronized(this) {
        if(_honeyRecordDao == null) {
          _honeyRecordDao = new HoneyRecordDao_Impl(this);
        }
        return _honeyRecordDao;
      }
    }
  }
}
