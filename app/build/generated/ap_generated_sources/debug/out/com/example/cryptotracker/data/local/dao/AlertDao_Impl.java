package com.example.cryptotracker.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.cryptotracker.data.local.Converters;
import com.example.cryptotracker.data.local.entity.AlertEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AlertDao_Impl implements AlertDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AlertEntity> __insertionAdapterOfAlertEntity;

  private final SharedSQLiteStatement __preparedStmtOfSetEnabled;

  public AlertDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAlertEntity = new EntityInsertionAdapter<AlertEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `alerts` (`id`,`coinId`,`targetPrice`,`aboveTarget`,`enabled`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final AlertEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.coinId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.coinId);
        }
        statement.bindDouble(3, entity.targetPrice);
        final int _tmp = entity.aboveTarget ? 1 : 0;
        statement.bindLong(4, _tmp);
        final int _tmp_1 = entity.enabled ? 1 : 0;
        statement.bindLong(5, _tmp_1);
        final Long _tmp_2 = Converters.fromDate(entity.createdAt);
        if (_tmp_2 == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, _tmp_2);
        }
      }
    };
    this.__preparedStmtOfSetEnabled = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE alerts SET enabled = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final AlertEntity alert) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfAlertEntity.insertAndReturnId(alert);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void setEnabled(final long alertId, final boolean enabled) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfSetEnabled.acquire();
    int _argIndex = 1;
    final int _tmp = enabled ? 1 : 0;
    _stmt.bindLong(_argIndex, _tmp);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, alertId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfSetEnabled.release(_stmt);
    }
  }

  @Override
  public LiveData<List<AlertEntity>> observeEnabledAlerts() {
    final String _sql = "SELECT `alerts`.`id` AS `id`, `alerts`.`coinId` AS `coinId`, `alerts`.`targetPrice` AS `targetPrice`, `alerts`.`aboveTarget` AS `aboveTarget`, `alerts`.`enabled` AS `enabled`, `alerts`.`createdAt` AS `createdAt` FROM alerts WHERE enabled = 1 ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"alerts"}, false, new Callable<List<AlertEntity>>() {
      @Override
      @Nullable
      public List<AlertEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfCoinId = 1;
          final int _cursorIndexOfTargetPrice = 2;
          final int _cursorIndexOfAboveTarget = 3;
          final int _cursorIndexOfEnabled = 4;
          final int _cursorIndexOfCreatedAt = 5;
          final List<AlertEntity> _result = new ArrayList<AlertEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final AlertEntity _item;
            _item = new AlertEntity();
            _item.id = _cursor.getLong(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfCoinId)) {
              _item.coinId = null;
            } else {
              _item.coinId = _cursor.getString(_cursorIndexOfCoinId);
            }
            _item.targetPrice = _cursor.getDouble(_cursorIndexOfTargetPrice);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfAboveTarget);
            _item.aboveTarget = _tmp != 0;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfEnabled);
            _item.enabled = _tmp_1 != 0;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            _item.createdAt = Converters.toDate(_tmp_2);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
