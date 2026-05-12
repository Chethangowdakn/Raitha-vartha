package com.raithavarta.app.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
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
public final class TipDao_Impl implements TipDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TipEntity> __insertionAdapterOfTipEntity;

  private final SharedSQLiteStatement __preparedStmtOfSetSaved;

  private final SharedSQLiteStatement __preparedStmtOfSetLiked;

  public TipDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTipEntity = new EntityInsertionAdapter<TipEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tips` (`id`,`crop`,`cropName`,`pestName`,`actionTip`,`kannadaTip`,`bestTime`,`district`,`soilType`,`imageRes`,`weatherSuitable`,`isLiked`,`isSaved`,`viewedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TipEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCrop() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCrop());
        }
        if (entity.getCropName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCropName());
        }
        if (entity.getPestName() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPestName());
        }
        if (entity.getActionTip() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getActionTip());
        }
        if (entity.getKannadaTip() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getKannadaTip());
        }
        if (entity.getBestTime() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getBestTime());
        }
        if (entity.getDistrict() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getDistrict());
        }
        if (entity.getSoilType() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getSoilType());
        }
        statement.bindLong(10, entity.getImageRes());
        final int _tmp = entity.getWeatherSuitable() ? 1 : 0;
        statement.bindLong(11, _tmp);
        final int _tmp_1 = entity.isLiked() ? 1 : 0;
        statement.bindLong(12, _tmp_1);
        final int _tmp_2 = entity.isSaved() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        statement.bindLong(14, entity.getViewedAt());
      }
    };
    this.__preparedStmtOfSetSaved = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tips SET isSaved = ?, viewedAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetLiked = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tips SET isLiked = ?, viewedAt = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsertTip(final TipEntity tip, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTipEntity.insert(tip);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object setSaved(final int tipId, final boolean saved, final long timestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetSaved.acquire();
        int _argIndex = 1;
        final int _tmp = saved ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, timestamp);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, tipId);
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
          __preparedStmtOfSetSaved.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setLiked(final int tipId, final boolean liked, final long timestamp,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetLiked.acquire();
        int _argIndex = 1;
        final int _tmp = liked ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, timestamp);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, tipId);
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
          __preparedStmtOfSetLiked.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TipEntity>> savedTips() {
    final String _sql = "SELECT * FROM tips WHERE isSaved = 1 ORDER BY viewedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tips"}, new Callable<List<TipEntity>>() {
      @Override
      @NonNull
      public List<TipEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCrop = CursorUtil.getColumnIndexOrThrow(_cursor, "crop");
          final int _cursorIndexOfCropName = CursorUtil.getColumnIndexOrThrow(_cursor, "cropName");
          final int _cursorIndexOfPestName = CursorUtil.getColumnIndexOrThrow(_cursor, "pestName");
          final int _cursorIndexOfActionTip = CursorUtil.getColumnIndexOrThrow(_cursor, "actionTip");
          final int _cursorIndexOfKannadaTip = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTip");
          final int _cursorIndexOfBestTime = CursorUtil.getColumnIndexOrThrow(_cursor, "bestTime");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSoilType = CursorUtil.getColumnIndexOrThrow(_cursor, "soilType");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfWeatherSuitable = CursorUtil.getColumnIndexOrThrow(_cursor, "weatherSuitable");
          final int _cursorIndexOfIsLiked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLiked");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final int _cursorIndexOfViewedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "viewedAt");
          final List<TipEntity> _result = new ArrayList<TipEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCrop;
            if (_cursor.isNull(_cursorIndexOfCrop)) {
              _tmpCrop = null;
            } else {
              _tmpCrop = _cursor.getString(_cursorIndexOfCrop);
            }
            final String _tmpCropName;
            if (_cursor.isNull(_cursorIndexOfCropName)) {
              _tmpCropName = null;
            } else {
              _tmpCropName = _cursor.getString(_cursorIndexOfCropName);
            }
            final String _tmpPestName;
            if (_cursor.isNull(_cursorIndexOfPestName)) {
              _tmpPestName = null;
            } else {
              _tmpPestName = _cursor.getString(_cursorIndexOfPestName);
            }
            final String _tmpActionTip;
            if (_cursor.isNull(_cursorIndexOfActionTip)) {
              _tmpActionTip = null;
            } else {
              _tmpActionTip = _cursor.getString(_cursorIndexOfActionTip);
            }
            final String _tmpKannadaTip;
            if (_cursor.isNull(_cursorIndexOfKannadaTip)) {
              _tmpKannadaTip = null;
            } else {
              _tmpKannadaTip = _cursor.getString(_cursorIndexOfKannadaTip);
            }
            final String _tmpBestTime;
            if (_cursor.isNull(_cursorIndexOfBestTime)) {
              _tmpBestTime = null;
            } else {
              _tmpBestTime = _cursor.getString(_cursorIndexOfBestTime);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSoilType;
            if (_cursor.isNull(_cursorIndexOfSoilType)) {
              _tmpSoilType = null;
            } else {
              _tmpSoilType = _cursor.getString(_cursorIndexOfSoilType);
            }
            final int _tmpImageRes;
            _tmpImageRes = _cursor.getInt(_cursorIndexOfImageRes);
            final boolean _tmpWeatherSuitable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfWeatherSuitable);
            _tmpWeatherSuitable = _tmp != 0;
            final boolean _tmpIsLiked;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsLiked);
            _tmpIsLiked = _tmp_1 != 0;
            final boolean _tmpIsSaved;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp_2 != 0;
            final long _tmpViewedAt;
            _tmpViewedAt = _cursor.getLong(_cursorIndexOfViewedAt);
            _item = new TipEntity(_tmpId,_tmpCrop,_tmpCropName,_tmpPestName,_tmpActionTip,_tmpKannadaTip,_tmpBestTime,_tmpDistrict,_tmpSoilType,_tmpImageRes,_tmpWeatherSuitable,_tmpIsLiked,_tmpIsSaved,_tmpViewedAt);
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
  public Flow<List<TipEntity>> favoriteTips() {
    final String _sql = "SELECT * FROM tips WHERE isLiked = 1 ORDER BY viewedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tips"}, new Callable<List<TipEntity>>() {
      @Override
      @NonNull
      public List<TipEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCrop = CursorUtil.getColumnIndexOrThrow(_cursor, "crop");
          final int _cursorIndexOfCropName = CursorUtil.getColumnIndexOrThrow(_cursor, "cropName");
          final int _cursorIndexOfPestName = CursorUtil.getColumnIndexOrThrow(_cursor, "pestName");
          final int _cursorIndexOfActionTip = CursorUtil.getColumnIndexOrThrow(_cursor, "actionTip");
          final int _cursorIndexOfKannadaTip = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTip");
          final int _cursorIndexOfBestTime = CursorUtil.getColumnIndexOrThrow(_cursor, "bestTime");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSoilType = CursorUtil.getColumnIndexOrThrow(_cursor, "soilType");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfWeatherSuitable = CursorUtil.getColumnIndexOrThrow(_cursor, "weatherSuitable");
          final int _cursorIndexOfIsLiked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLiked");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final int _cursorIndexOfViewedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "viewedAt");
          final List<TipEntity> _result = new ArrayList<TipEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCrop;
            if (_cursor.isNull(_cursorIndexOfCrop)) {
              _tmpCrop = null;
            } else {
              _tmpCrop = _cursor.getString(_cursorIndexOfCrop);
            }
            final String _tmpCropName;
            if (_cursor.isNull(_cursorIndexOfCropName)) {
              _tmpCropName = null;
            } else {
              _tmpCropName = _cursor.getString(_cursorIndexOfCropName);
            }
            final String _tmpPestName;
            if (_cursor.isNull(_cursorIndexOfPestName)) {
              _tmpPestName = null;
            } else {
              _tmpPestName = _cursor.getString(_cursorIndexOfPestName);
            }
            final String _tmpActionTip;
            if (_cursor.isNull(_cursorIndexOfActionTip)) {
              _tmpActionTip = null;
            } else {
              _tmpActionTip = _cursor.getString(_cursorIndexOfActionTip);
            }
            final String _tmpKannadaTip;
            if (_cursor.isNull(_cursorIndexOfKannadaTip)) {
              _tmpKannadaTip = null;
            } else {
              _tmpKannadaTip = _cursor.getString(_cursorIndexOfKannadaTip);
            }
            final String _tmpBestTime;
            if (_cursor.isNull(_cursorIndexOfBestTime)) {
              _tmpBestTime = null;
            } else {
              _tmpBestTime = _cursor.getString(_cursorIndexOfBestTime);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSoilType;
            if (_cursor.isNull(_cursorIndexOfSoilType)) {
              _tmpSoilType = null;
            } else {
              _tmpSoilType = _cursor.getString(_cursorIndexOfSoilType);
            }
            final int _tmpImageRes;
            _tmpImageRes = _cursor.getInt(_cursorIndexOfImageRes);
            final boolean _tmpWeatherSuitable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfWeatherSuitable);
            _tmpWeatherSuitable = _tmp != 0;
            final boolean _tmpIsLiked;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsLiked);
            _tmpIsLiked = _tmp_1 != 0;
            final boolean _tmpIsSaved;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp_2 != 0;
            final long _tmpViewedAt;
            _tmpViewedAt = _cursor.getLong(_cursorIndexOfViewedAt);
            _item = new TipEntity(_tmpId,_tmpCrop,_tmpCropName,_tmpPestName,_tmpActionTip,_tmpKannadaTip,_tmpBestTime,_tmpDistrict,_tmpSoilType,_tmpImageRes,_tmpWeatherSuitable,_tmpIsLiked,_tmpIsSaved,_tmpViewedAt);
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
  public Flow<List<TipEntity>> recentlyViewedTips() {
    final String _sql = "SELECT * FROM tips ORDER BY viewedAt DESC LIMIT 20";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tips"}, new Callable<List<TipEntity>>() {
      @Override
      @NonNull
      public List<TipEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCrop = CursorUtil.getColumnIndexOrThrow(_cursor, "crop");
          final int _cursorIndexOfCropName = CursorUtil.getColumnIndexOrThrow(_cursor, "cropName");
          final int _cursorIndexOfPestName = CursorUtil.getColumnIndexOrThrow(_cursor, "pestName");
          final int _cursorIndexOfActionTip = CursorUtil.getColumnIndexOrThrow(_cursor, "actionTip");
          final int _cursorIndexOfKannadaTip = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTip");
          final int _cursorIndexOfBestTime = CursorUtil.getColumnIndexOrThrow(_cursor, "bestTime");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSoilType = CursorUtil.getColumnIndexOrThrow(_cursor, "soilType");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfWeatherSuitable = CursorUtil.getColumnIndexOrThrow(_cursor, "weatherSuitable");
          final int _cursorIndexOfIsLiked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLiked");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final int _cursorIndexOfViewedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "viewedAt");
          final List<TipEntity> _result = new ArrayList<TipEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCrop;
            if (_cursor.isNull(_cursorIndexOfCrop)) {
              _tmpCrop = null;
            } else {
              _tmpCrop = _cursor.getString(_cursorIndexOfCrop);
            }
            final String _tmpCropName;
            if (_cursor.isNull(_cursorIndexOfCropName)) {
              _tmpCropName = null;
            } else {
              _tmpCropName = _cursor.getString(_cursorIndexOfCropName);
            }
            final String _tmpPestName;
            if (_cursor.isNull(_cursorIndexOfPestName)) {
              _tmpPestName = null;
            } else {
              _tmpPestName = _cursor.getString(_cursorIndexOfPestName);
            }
            final String _tmpActionTip;
            if (_cursor.isNull(_cursorIndexOfActionTip)) {
              _tmpActionTip = null;
            } else {
              _tmpActionTip = _cursor.getString(_cursorIndexOfActionTip);
            }
            final String _tmpKannadaTip;
            if (_cursor.isNull(_cursorIndexOfKannadaTip)) {
              _tmpKannadaTip = null;
            } else {
              _tmpKannadaTip = _cursor.getString(_cursorIndexOfKannadaTip);
            }
            final String _tmpBestTime;
            if (_cursor.isNull(_cursorIndexOfBestTime)) {
              _tmpBestTime = null;
            } else {
              _tmpBestTime = _cursor.getString(_cursorIndexOfBestTime);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSoilType;
            if (_cursor.isNull(_cursorIndexOfSoilType)) {
              _tmpSoilType = null;
            } else {
              _tmpSoilType = _cursor.getString(_cursorIndexOfSoilType);
            }
            final int _tmpImageRes;
            _tmpImageRes = _cursor.getInt(_cursorIndexOfImageRes);
            final boolean _tmpWeatherSuitable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfWeatherSuitable);
            _tmpWeatherSuitable = _tmp != 0;
            final boolean _tmpIsLiked;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsLiked);
            _tmpIsLiked = _tmp_1 != 0;
            final boolean _tmpIsSaved;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp_2 != 0;
            final long _tmpViewedAt;
            _tmpViewedAt = _cursor.getLong(_cursorIndexOfViewedAt);
            _item = new TipEntity(_tmpId,_tmpCrop,_tmpCropName,_tmpPestName,_tmpActionTip,_tmpKannadaTip,_tmpBestTime,_tmpDistrict,_tmpSoilType,_tmpImageRes,_tmpWeatherSuitable,_tmpIsLiked,_tmpIsSaved,_tmpViewedAt);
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
  public Object allStoredTips(final Continuation<? super List<TipEntity>> $completion) {
    final String _sql = "SELECT * FROM tips";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TipEntity>>() {
      @Override
      @NonNull
      public List<TipEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCrop = CursorUtil.getColumnIndexOrThrow(_cursor, "crop");
          final int _cursorIndexOfCropName = CursorUtil.getColumnIndexOrThrow(_cursor, "cropName");
          final int _cursorIndexOfPestName = CursorUtil.getColumnIndexOrThrow(_cursor, "pestName");
          final int _cursorIndexOfActionTip = CursorUtil.getColumnIndexOrThrow(_cursor, "actionTip");
          final int _cursorIndexOfKannadaTip = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTip");
          final int _cursorIndexOfBestTime = CursorUtil.getColumnIndexOrThrow(_cursor, "bestTime");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSoilType = CursorUtil.getColumnIndexOrThrow(_cursor, "soilType");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfWeatherSuitable = CursorUtil.getColumnIndexOrThrow(_cursor, "weatherSuitable");
          final int _cursorIndexOfIsLiked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLiked");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final int _cursorIndexOfViewedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "viewedAt");
          final List<TipEntity> _result = new ArrayList<TipEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCrop;
            if (_cursor.isNull(_cursorIndexOfCrop)) {
              _tmpCrop = null;
            } else {
              _tmpCrop = _cursor.getString(_cursorIndexOfCrop);
            }
            final String _tmpCropName;
            if (_cursor.isNull(_cursorIndexOfCropName)) {
              _tmpCropName = null;
            } else {
              _tmpCropName = _cursor.getString(_cursorIndexOfCropName);
            }
            final String _tmpPestName;
            if (_cursor.isNull(_cursorIndexOfPestName)) {
              _tmpPestName = null;
            } else {
              _tmpPestName = _cursor.getString(_cursorIndexOfPestName);
            }
            final String _tmpActionTip;
            if (_cursor.isNull(_cursorIndexOfActionTip)) {
              _tmpActionTip = null;
            } else {
              _tmpActionTip = _cursor.getString(_cursorIndexOfActionTip);
            }
            final String _tmpKannadaTip;
            if (_cursor.isNull(_cursorIndexOfKannadaTip)) {
              _tmpKannadaTip = null;
            } else {
              _tmpKannadaTip = _cursor.getString(_cursorIndexOfKannadaTip);
            }
            final String _tmpBestTime;
            if (_cursor.isNull(_cursorIndexOfBestTime)) {
              _tmpBestTime = null;
            } else {
              _tmpBestTime = _cursor.getString(_cursorIndexOfBestTime);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSoilType;
            if (_cursor.isNull(_cursorIndexOfSoilType)) {
              _tmpSoilType = null;
            } else {
              _tmpSoilType = _cursor.getString(_cursorIndexOfSoilType);
            }
            final int _tmpImageRes;
            _tmpImageRes = _cursor.getInt(_cursorIndexOfImageRes);
            final boolean _tmpWeatherSuitable;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfWeatherSuitable);
            _tmpWeatherSuitable = _tmp != 0;
            final boolean _tmpIsLiked;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsLiked);
            _tmpIsLiked = _tmp_1 != 0;
            final boolean _tmpIsSaved;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp_2 != 0;
            final long _tmpViewedAt;
            _tmpViewedAt = _cursor.getLong(_cursorIndexOfViewedAt);
            _item = new TipEntity(_tmpId,_tmpCrop,_tmpCropName,_tmpPestName,_tmpActionTip,_tmpKannadaTip,_tmpBestTime,_tmpDistrict,_tmpSoilType,_tmpImageRes,_tmpWeatherSuitable,_tmpIsLiked,_tmpIsSaved,_tmpViewedAt);
            _result.add(_item);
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
