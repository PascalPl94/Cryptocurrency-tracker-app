package com.example.cryptotracker.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.cryptotracker.data.local.entity.PricePointEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class PriceHistoryDao_Impl implements PriceHistoryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PricePointEntity> __insertionAdapterOfPricePointEntity;

  private final SharedSQLiteStatement __preparedStmtOfPruneOlderThan;

  public PriceHistoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPricePointEntity = new EntityInsertionAdapter<PricePointEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `price_points` (`coinId`,`timestamp`,`range`,`price`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PricePointEntity entity) {
        if (entity.coinId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.coinId);
        }
        statement.bindLong(2, entity.timestamp);
        if (entity.range == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.range);
        }
        statement.bindDouble(4, entity.price);
      }
    };
    this.__preparedStmtOfPruneOlderThan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM price_points WHERE coinId = ? AND range = ? AND timestamp < ?";
        return _query;
      }
    };
  }

  @Override
  public void upsertAll(final List<PricePointEntity> points) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfPricePointEntity.insert(points);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void pruneOlderThan(final String coinId, final String range, final long before) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfPruneOlderThan.acquire();
    int _argIndex = 1;
    if (coinId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, coinId);
    }
    _argIndex = 2;
    if (range == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, range);
    }
    _argIndex = 3;
    _stmt.bindLong(_argIndex, before);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfPruneOlderThan.release(_stmt);
    }
  }

  @Override
  public LiveData<List<PricePointEntity>> observeHistory(final String coinId, final String range) {
    final String _sql = "SELECT * FROM price_points WHERE coinId = ? AND range = ? ORDER BY timestamp ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (coinId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, coinId);
    }
    _argIndex = 2;
    if (range == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, range);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"price_points"}, false, new Callable<List<PricePointEntity>>() {
      @Override
      @Nullable
      public List<PricePointEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCoinId = CursorUtil.getColumnIndexOrThrow(_cursor, "coinId");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfRange = CursorUtil.getColumnIndexOrThrow(_cursor, "range");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final List<PricePointEntity> _result = new ArrayList<PricePointEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PricePointEntity _item;
            _item = new PricePointEntity();
            if (_cursor.isNull(_cursorIndexOfCoinId)) {
              _item.coinId = null;
            } else {
              _item.coinId = _cursor.getString(_cursorIndexOfCoinId);
            }
            _item.timestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            if (_cursor.isNull(_cursorIndexOfRange)) {
              _item.range = null;
            } else {
              _item.range = _cursor.getString(_cursorIndexOfRange);
            }
            _item.price = _cursor.getDouble(_cursorIndexOfPrice);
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
