package com.example.cryptotracker.data.local.dao;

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
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.cryptotracker.data.local.Converters;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CoinDao_Impl implements CoinDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CoinEntity> __insertionAdapterOfCoinEntity;

  private final EntityDeletionOrUpdateAdapter<CoinEntity> __updateAdapterOfCoinEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearTrending;

  public CoinDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCoinEntity = new EntityInsertionAdapter<CoinEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `coins` (`id`,`name`,`symbol`,`imageUrl`,`currentPrice`,`marketCap`,`totalVolume`,`high24h`,`low24h`,`priceChangePercentage24h`,`marketCapChangePercentage24h`,`circulatingSupply`,`totalSupply`,`maxSupply`,`ath`,`atl`,`marketCapRank`,`description`,`trending`,`sparkline`,`lastUpdated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final CoinEntity entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.symbol == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.symbol);
        }
        if (entity.imageUrl == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.imageUrl);
        }
        statement.bindDouble(5, entity.currentPrice);
        statement.bindDouble(6, entity.marketCap);
        statement.bindDouble(7, entity.totalVolume);
        statement.bindDouble(8, entity.high24h);
        statement.bindDouble(9, entity.low24h);
        statement.bindDouble(10, entity.priceChangePercentage24h);
        statement.bindDouble(11, entity.marketCapChangePercentage24h);
        statement.bindDouble(12, entity.circulatingSupply);
        statement.bindDouble(13, entity.totalSupply);
        statement.bindDouble(14, entity.maxSupply);
        statement.bindDouble(15, entity.ath);
        statement.bindDouble(16, entity.atl);
        statement.bindLong(17, entity.marketCapRank);
        if (entity.description == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.description);
        }
        final int _tmp = entity.trending ? 1 : 0;
        statement.bindLong(19, _tmp);
        final String _tmp_1 = Converters.fromDoubleList(entity.sparkline);
        if (_tmp_1 == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, _tmp_1);
        }
        final Long _tmp_2 = Converters.fromDate(entity.lastUpdated);
        if (_tmp_2 == null) {
          statement.bindNull(21);
        } else {
          statement.bindLong(21, _tmp_2);
        }
      }
    };
    this.__updateAdapterOfCoinEntity = new EntityDeletionOrUpdateAdapter<CoinEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `coins` SET `id` = ?,`name` = ?,`symbol` = ?,`imageUrl` = ?,`currentPrice` = ?,`marketCap` = ?,`totalVolume` = ?,`high24h` = ?,`low24h` = ?,`priceChangePercentage24h` = ?,`marketCapChangePercentage24h` = ?,`circulatingSupply` = ?,`totalSupply` = ?,`maxSupply` = ?,`ath` = ?,`atl` = ?,`marketCapRank` = ?,`description` = ?,`trending` = ?,`sparkline` = ?,`lastUpdated` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final CoinEntity entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.symbol == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.symbol);
        }
        if (entity.imageUrl == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.imageUrl);
        }
        statement.bindDouble(5, entity.currentPrice);
        statement.bindDouble(6, entity.marketCap);
        statement.bindDouble(7, entity.totalVolume);
        statement.bindDouble(8, entity.high24h);
        statement.bindDouble(9, entity.low24h);
        statement.bindDouble(10, entity.priceChangePercentage24h);
        statement.bindDouble(11, entity.marketCapChangePercentage24h);
        statement.bindDouble(12, entity.circulatingSupply);
        statement.bindDouble(13, entity.totalSupply);
        statement.bindDouble(14, entity.maxSupply);
        statement.bindDouble(15, entity.ath);
        statement.bindDouble(16, entity.atl);
        statement.bindLong(17, entity.marketCapRank);
        if (entity.description == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.description);
        }
        final int _tmp = entity.trending ? 1 : 0;
        statement.bindLong(19, _tmp);
        final String _tmp_1 = Converters.fromDoubleList(entity.sparkline);
        if (_tmp_1 == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, _tmp_1);
        }
        final Long _tmp_2 = Converters.fromDate(entity.lastUpdated);
        if (_tmp_2 == null) {
          statement.bindNull(21);
        } else {
          statement.bindLong(21, _tmp_2);
        }
        if (entity.id == null) {
          statement.bindNull(22);
        } else {
          statement.bindString(22, entity.id);
        }
      }
    };
    this.__preparedStmtOfClearTrending = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE coins SET trending = 0";
        return _query;
      }
    };
  }

  @Override
  public void upsertAll(final List<CoinEntity> coins) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfCoinEntity.insert(coins);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void upsert(final CoinEntity coin) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfCoinEntity.insert(coin);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final CoinEntity coin) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfCoinEntity.handle(coin);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void replaceTrending(final List<String> coinIds) {
    __db.beginTransaction();
    try {
      CoinDao.super.replaceTrending(coinIds);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void clearTrending() {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfClearTrending.acquire();
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfClearTrending.release(_stmt);
    }
  }

  @Override
  public LiveData<List<CoinEntity>> topCoins(final int limit) {
    final String _sql = "SELECT * FROM coins ORDER BY marketCapRank ASC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<List<CoinEntity>>() {
      @Override
      @Nullable
      public List<CoinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CoinEntity _item;
            _item = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _item.symbol = null;
            } else {
              _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _item.imageUrl = null;
            } else {
              _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _item.ath = _cursor.getDouble(_cursorIndexOfAth);
            _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _item.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _item.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _item.lastUpdated = Converters.toDate(_tmp_2);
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
  public LiveData<List<CoinEntity>> trendingCoins(final int limit) {
    final String _sql = "SELECT * FROM coins WHERE trending = 1 ORDER BY marketCapRank ASC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<List<CoinEntity>>() {
      @Override
      @Nullable
      public List<CoinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CoinEntity _item;
            _item = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _item.symbol = null;
            } else {
              _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _item.imageUrl = null;
            } else {
              _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _item.ath = _cursor.getDouble(_cursorIndexOfAth);
            _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _item.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _item.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _item.lastUpdated = Converters.toDate(_tmp_2);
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
  public LiveData<List<CoinEntity>> gainers(final int limit) {
    final String _sql = "SELECT * FROM coins ORDER BY priceChangePercentage24h DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<List<CoinEntity>>() {
      @Override
      @Nullable
      public List<CoinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CoinEntity _item;
            _item = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _item.symbol = null;
            } else {
              _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _item.imageUrl = null;
            } else {
              _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _item.ath = _cursor.getDouble(_cursorIndexOfAth);
            _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _item.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _item.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _item.lastUpdated = Converters.toDate(_tmp_2);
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
  public LiveData<List<CoinEntity>> losers(final int limit) {
    final String _sql = "SELECT * FROM coins ORDER BY priceChangePercentage24h ASC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<List<CoinEntity>>() {
      @Override
      @Nullable
      public List<CoinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CoinEntity _item;
            _item = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _item.symbol = null;
            } else {
              _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _item.imageUrl = null;
            } else {
              _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _item.ath = _cursor.getDouble(_cursorIndexOfAth);
            _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _item.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _item.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _item.lastUpdated = Converters.toDate(_tmp_2);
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
  public LiveData<CoinEntity> observeCoin(final String coinId) {
    final String _sql = "SELECT * FROM coins WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (coinId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, coinId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<CoinEntity>() {
      @Override
      @Nullable
      public CoinEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final CoinEntity _result;
          if (_cursor.moveToFirst()) {
            _result = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _result.id = null;
            } else {
              _result.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _result.name = null;
            } else {
              _result.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _result.symbol = null;
            } else {
              _result.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _result.imageUrl = null;
            } else {
              _result.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _result.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _result.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _result.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _result.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _result.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _result.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _result.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _result.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _result.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _result.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _result.ath = _cursor.getDouble(_cursorIndexOfAth);
            _result.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _result.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _result.description = null;
            } else {
              _result.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _result.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _result.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _result.lastUpdated = Converters.toDate(_tmp_2);
          } else {
            _result = null;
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
  public CoinEntity getCoin(final String coinId) {
    final String _sql = "SELECT * FROM coins WHERE id = ? LIMIT 1";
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
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
      final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
      final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
      final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
      final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
      final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
      final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
      final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
      final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
      final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
      final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
      final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
      final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
      final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
      final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
      final CoinEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new CoinEntity();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfName)) {
          _result.name = null;
        } else {
          _result.name = _cursor.getString(_cursorIndexOfName);
        }
        if (_cursor.isNull(_cursorIndexOfSymbol)) {
          _result.symbol = null;
        } else {
          _result.symbol = _cursor.getString(_cursorIndexOfSymbol);
        }
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _result.imageUrl = null;
        } else {
          _result.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _result.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
        _result.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
        _result.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
        _result.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
        _result.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
        _result.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
        _result.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
        _result.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
        _result.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
        _result.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
        _result.ath = _cursor.getDouble(_cursorIndexOfAth);
        _result.atl = _cursor.getDouble(_cursorIndexOfAtl);
        _result.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _result.description = null;
        } else {
          _result.description = _cursor.getString(_cursorIndexOfDescription);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfTrending);
        _result.trending = _tmp != 0;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSparkline)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
        }
        _result.sparkline = Converters.toDoubleList(_tmp_1);
        final Long _tmp_2;
        if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
          _tmp_2 = null;
        } else {
          _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
        }
        _result.lastUpdated = Converters.toDate(_tmp_2);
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
  public LiveData<List<CoinEntity>> search(final String query, final double minPrice,
      final double maxPrice, final String sort) {
    final String _sql = "SELECT * FROM coins WHERE (? = '' OR name LIKE '%' || ? || '%' OR symbol LIKE '%' || ? || '%') AND currentPrice >= ? AND currentPrice <= ? ORDER BY CASE WHEN ? = 'rank' THEN marketCapRank END ASC, CASE WHEN ? = 'price_desc' THEN currentPrice END DESC, CASE WHEN ? = 'change_desc' THEN priceChangePercentage24h END DESC, name COLLATE NOCASE ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 8);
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
    _argIndex = 3;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 4;
    _statement.bindDouble(_argIndex, minPrice);
    _argIndex = 5;
    _statement.bindDouble(_argIndex, maxPrice);
    _argIndex = 6;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    _argIndex = 7;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    _argIndex = 8;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins"}, false, new Callable<List<CoinEntity>>() {
      @Override
      @Nullable
      public List<CoinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
          final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
          final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
          final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
          final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
          final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
          final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
          final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
          final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
          final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
          final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
          final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
          final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
          final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CoinEntity _item;
            _item = new CoinEntity();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfSymbol)) {
              _item.symbol = null;
            } else {
              _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
            }
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _item.imageUrl = null;
            } else {
              _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
            _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
            _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
            _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
            _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
            _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
            _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
            _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
            _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
            _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
            _item.ath = _cursor.getDouble(_cursorIndexOfAth);
            _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
            _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfTrending);
            _item.trending = _tmp != 0;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSparkline)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
            }
            _item.sparkline = Converters.toDoubleList(_tmp_1);
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
            }
            _item.lastUpdated = Converters.toDate(_tmp_2);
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
  public List<CoinEntity> searchNow(final String query, final double minPrice,
      final double maxPrice, final String sort, final int limit) {
    final String _sql = "SELECT * FROM coins WHERE (? = '' OR name LIKE '%' || ? || '%' OR symbol LIKE '%' || ? || '%') AND currentPrice >= ? AND currentPrice <= ? ORDER BY CASE WHEN ? = 'rank' THEN marketCapRank END ASC, CASE WHEN ? = 'price_desc' THEN currentPrice END DESC, CASE WHEN ? = 'change_desc' THEN priceChangePercentage24h END DESC, name COLLATE NOCASE ASC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 9);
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
    _argIndex = 3;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 4;
    _statement.bindDouble(_argIndex, minPrice);
    _argIndex = 5;
    _statement.bindDouble(_argIndex, maxPrice);
    _argIndex = 6;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    _argIndex = 7;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    _argIndex = 8;
    if (sort == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, sort);
    }
    _argIndex = 9;
    _statement.bindLong(_argIndex, limit);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfSymbol = CursorUtil.getColumnIndexOrThrow(_cursor, "symbol");
      final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
      final int _cursorIndexOfCurrentPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPrice");
      final int _cursorIndexOfMarketCap = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCap");
      final int _cursorIndexOfTotalVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolume");
      final int _cursorIndexOfHigh24h = CursorUtil.getColumnIndexOrThrow(_cursor, "high24h");
      final int _cursorIndexOfLow24h = CursorUtil.getColumnIndexOrThrow(_cursor, "low24h");
      final int _cursorIndexOfPriceChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "priceChangePercentage24h");
      final int _cursorIndexOfMarketCapChangePercentage24h = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapChangePercentage24h");
      final int _cursorIndexOfCirculatingSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "circulatingSupply");
      final int _cursorIndexOfTotalSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSupply");
      final int _cursorIndexOfMaxSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "maxSupply");
      final int _cursorIndexOfAth = CursorUtil.getColumnIndexOrThrow(_cursor, "ath");
      final int _cursorIndexOfAtl = CursorUtil.getColumnIndexOrThrow(_cursor, "atl");
      final int _cursorIndexOfMarketCapRank = CursorUtil.getColumnIndexOrThrow(_cursor, "marketCapRank");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfTrending = CursorUtil.getColumnIndexOrThrow(_cursor, "trending");
      final int _cursorIndexOfSparkline = CursorUtil.getColumnIndexOrThrow(_cursor, "sparkline");
      final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
      final List<CoinEntity> _result = new ArrayList<CoinEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final CoinEntity _item;
        _item = new CoinEntity();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _item.id = null;
        } else {
          _item.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfName)) {
          _item.name = null;
        } else {
          _item.name = _cursor.getString(_cursorIndexOfName);
        }
        if (_cursor.isNull(_cursorIndexOfSymbol)) {
          _item.symbol = null;
        } else {
          _item.symbol = _cursor.getString(_cursorIndexOfSymbol);
        }
        if (_cursor.isNull(_cursorIndexOfImageUrl)) {
          _item.imageUrl = null;
        } else {
          _item.imageUrl = _cursor.getString(_cursorIndexOfImageUrl);
        }
        _item.currentPrice = _cursor.getDouble(_cursorIndexOfCurrentPrice);
        _item.marketCap = _cursor.getDouble(_cursorIndexOfMarketCap);
        _item.totalVolume = _cursor.getDouble(_cursorIndexOfTotalVolume);
        _item.high24h = _cursor.getDouble(_cursorIndexOfHigh24h);
        _item.low24h = _cursor.getDouble(_cursorIndexOfLow24h);
        _item.priceChangePercentage24h = _cursor.getDouble(_cursorIndexOfPriceChangePercentage24h);
        _item.marketCapChangePercentage24h = _cursor.getDouble(_cursorIndexOfMarketCapChangePercentage24h);
        _item.circulatingSupply = _cursor.getDouble(_cursorIndexOfCirculatingSupply);
        _item.totalSupply = _cursor.getDouble(_cursorIndexOfTotalSupply);
        _item.maxSupply = _cursor.getDouble(_cursorIndexOfMaxSupply);
        _item.ath = _cursor.getDouble(_cursorIndexOfAth);
        _item.atl = _cursor.getDouble(_cursorIndexOfAtl);
        _item.marketCapRank = _cursor.getInt(_cursorIndexOfMarketCapRank);
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _item.description = null;
        } else {
          _item.description = _cursor.getString(_cursorIndexOfDescription);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfTrending);
        _item.trending = _tmp != 0;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSparkline)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSparkline);
        }
        _item.sparkline = Converters.toDoubleList(_tmp_1);
        final Long _tmp_2;
        if (_cursor.isNull(_cursorIndexOfLastUpdated)) {
          _tmp_2 = null;
        } else {
          _tmp_2 = _cursor.getLong(_cursorIndexOfLastUpdated);
        }
        _item.lastUpdated = Converters.toDate(_tmp_2);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public void markTrending(final List<String> coinIds) {
    __db.assertNotSuspendingTransaction();
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("UPDATE coins SET trending = 1 WHERE id IN (");
    final int _inputSize = coinIds == null ? 1 : coinIds.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
    int _argIndex = 1;
    if (coinIds == null) {
      _stmt.bindNull(_argIndex);
    } else {
      for (String _item : coinIds) {
        if (_item == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _item);
        }
        _argIndex++;
      }
    }
    __db.beginTransaction();
    try {
      _stmt.executeUpdateDelete();
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
