package com.raithavarta.app.database;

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
public final class RaithaDatabase_Impl extends RaithaDatabase {
  private volatile TipDao _tipDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `tips` (`id` INTEGER NOT NULL, `crop` TEXT NOT NULL, `cropName` TEXT NOT NULL, `pestName` TEXT NOT NULL, `actionTip` TEXT NOT NULL, `kannadaTip` TEXT NOT NULL, `bestTime` TEXT NOT NULL, `district` TEXT NOT NULL, `soilType` TEXT NOT NULL, `imageRes` INTEGER NOT NULL, `weatherSuitable` INTEGER NOT NULL, `isLiked` INTEGER NOT NULL, `isSaved` INTEGER NOT NULL, `viewedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c978872f7c664dececa43b84f5e250eb')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `tips`");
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
        final HashMap<String, TableInfo.Column> _columnsTips = new HashMap<String, TableInfo.Column>(14);
        _columnsTips.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("crop", new TableInfo.Column("crop", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("cropName", new TableInfo.Column("cropName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("pestName", new TableInfo.Column("pestName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("actionTip", new TableInfo.Column("actionTip", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("kannadaTip", new TableInfo.Column("kannadaTip", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("bestTime", new TableInfo.Column("bestTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("district", new TableInfo.Column("district", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("soilType", new TableInfo.Column("soilType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("imageRes", new TableInfo.Column("imageRes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("weatherSuitable", new TableInfo.Column("weatherSuitable", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("isLiked", new TableInfo.Column("isLiked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("isSaved", new TableInfo.Column("isSaved", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTips.put("viewedAt", new TableInfo.Column("viewedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTips = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTips = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTips = new TableInfo("tips", _columnsTips, _foreignKeysTips, _indicesTips);
        final TableInfo _existingTips = TableInfo.read(db, "tips");
        if (!_infoTips.equals(_existingTips)) {
          return new RoomOpenHelper.ValidationResult(false, "tips(com.raithavarta.app.database.TipEntity).\n"
                  + " Expected:\n" + _infoTips + "\n"
                  + " Found:\n" + _existingTips);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "c978872f7c664dececa43b84f5e250eb", "2defb6ba352ab922dc83a396ec98963b");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "tips");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `tips`");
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
    _typeConvertersMap.put(TipDao.class, TipDao_Impl.getRequiredConverters());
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
  public TipDao tipDao() {
    if (_tipDao != null) {
      return _tipDao;
    } else {
      synchronized(this) {
        if(_tipDao == null) {
          _tipDao = new TipDao_Impl(this);
        }
        return _tipDao;
      }
    }
  }
}
