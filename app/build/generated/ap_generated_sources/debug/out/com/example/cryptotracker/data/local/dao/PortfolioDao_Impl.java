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
import com.example.cryptotracker.data.local.Converters;
import com.example.cryptotracker.data.local.entity.PortfolioAssetEntity;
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
public final class PortfolioDao_Impl implements PortfolioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PortfolioAssetEntity> __insertionAdapterOfPortfolioAssetEntity;

  private final SharedSQLiteStatement __preparedStmtOfIncreaseQuantity;

  public PortfolioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPortfolioAssetEntity = new EntityInsertionAdapter<PortfolioAssetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `portfolio_assets` (`id`,`coinId`,`quantity`,`averageBuyPrice`,`notes`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PortfolioAssetEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.coinId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.coinId);
        }
        statement.bindDouble(3, entity.quantity);
        statement.bindDouble(4, entity.averageBuyPrice);
        if (entity.notes == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.notes);
        }
        final Long _tmp = Converters.fromDate(entity.createdAt);
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, _tmp);
        }
        final Long _tmp_1 = Converters.fromDate(entity.updatedAt);
        if (_tmp_1 == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, _tmp_1);
        }
      }
    };
    this.__preparedStmtOfIncreaseQuantity = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE portfolio_assets SET quantity = quantity + ?, updatedAt = ? WHERE coinId = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final PortfolioAssetEntity asset) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfPortfolioAssetEntity.insertAndReturnId(asset);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void increaseQuantity(final String coinId, final double quantity, final long updatedAt) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfIncreaseQuantity.acquire();
    int _argIndex = 1;
    _stmt.bindDouble(_argIndex, quantity);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, updatedAt);
    _argIndex = 3;
    if (coinId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, coinId);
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
      __preparedStmtOfIncreaseQuantity.release(_stmt);
    }
  }

  @Override
  public LiveData<List<PortfolioAssetEntity>> observeAssets() {
    final String _sql = "SELECT `portfolio_assets`.`id` AS `id`, `portfolio_assets`.`coinId` AS `coinId`, `portfolio_assets`.`quantity` AS `quantity`, `portfolio_assets`.`averageBuyPrice` AS `averageBuyPrice`, `portfolio_assets`.`notes` AS `notes`, `portfolio_assets`.`createdAt` AS `createdAt`, `portfolio_assets`.`updatedAt` AS `updatedAt` FROM portfolio_assets ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"portfolio_assets"}, false, new Callable<List<PortfolioAssetEntity>>() {
      @Override
      @Nullable
      public List<PortfolioAssetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfCoinId = 1;
          final int _cursorIndexOfQuantity = 2;
          final int _cursorIndexOfAverageBuyPrice = 3;
          final int _cursorIndexOfNotes = 4;
          final int _cursorIndexOfCreatedAt = 5;
          final int _cursorIndexOfUpdatedAt = 6;
          final List<PortfolioAssetEntity> _result = new ArrayList<PortfolioAssetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PortfolioAssetEntity _item;
            _item = new PortfolioAssetEntity();
            _item.id = _cursor.getLong(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfCoinId)) {
              _item.coinId = null;
            } else {
              _item.coinId = _cursor.getString(_cursorIndexOfCoinId);
            }
            _item.quantity = _cursor.getDouble(_cursorIndexOfQuantity);
            _item.averageBuyPrice = _cursor.getDouble(_cursorIndexOfAverageBuyPrice);
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _item.notes = null;
            } else {
              _item.notes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            _item.createdAt = Converters.toDate(_tmp);
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfUpdatedAt);
            }
            _item.updatedAt = Converters.toDate(_tmp_1);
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
  public PortfolioAssetEntity getAssetForCoin(final String coinId) {
    final String _sql = "SELECT * FROM portfolio_assets WHERE coinId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (coinId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, coinId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfCoinId = CursorUtil.getColumnIndexOrThrow(_cursor, "coinId");
      final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
      final int _cursorIndexOfAverageBuyPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "averageBuyPrice");
      final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
      final PortfolioAssetEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new PortfolioAssetEntity();
        _result.id = _cursor.getLong(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfCoinId)) {
          _result.coinId = null;
        } else {
          _result.coinId = _cursor.getString(_cursorIndexOfCoinId);
        }
        _result.quantity = _cursor.getDouble(_cursorIndexOfQuantity);
        _result.averageBuyPrice = _cursor.getDouble(_cursorIndexOfAverageBuyPrice);
        if (_cursor.isNull(_cursorIndexOfNotes)) {
          _result.notes = null;
        } else {
          _result.notes = _cursor.getString(_cursorIndexOfNotes);
        }
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
        }
        _result.createdAt = Converters.toDate(_tmp);
        final Long _tmp_1;
        if (_cursor.isNull(_cursorIndexOfUpdatedAt)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getLong(_cursorIndexOfUpdatedAt);
        }
        _result.updatedAt = Converters.toDate(_tmp_1);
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
