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
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.cryptotracker.data.local.Converters;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.WatchlistCoinCrossRef;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;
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
public final class WatchlistDao_Impl implements WatchlistDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WatchlistEntity> __insertionAdapterOfWatchlistEntity;

  private final EntityInsertionAdapter<WatchlistCoinCrossRef> __insertionAdapterOfWatchlistCoinCrossRef;

  private final EntityDeletionOrUpdateAdapter<WatchlistEntity> __deletionAdapterOfWatchlistEntity;

  private final EntityDeletionOrUpdateAdapter<WatchlistEntity> __updateAdapterOfWatchlistEntity;

  private final SharedSQLiteStatement __preparedStmtOfRemoveCoin;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCoinOrder;

  public WatchlistDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWatchlistEntity = new EntityInsertionAdapter<WatchlistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `watchlists` (`id`,`name`,`sortOrder`,`createdAt`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WatchlistEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        statement.bindLong(3, entity.sortOrder);
        final Long _tmp = Converters.fromDate(entity.createdAt);
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, _tmp);
        }
      }
    };
    this.__insertionAdapterOfWatchlistCoinCrossRef = new EntityInsertionAdapter<WatchlistCoinCrossRef>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `watchlist_coins` (`watchlistId`,`coinId`,`sortOrder`,`addedAt`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WatchlistCoinCrossRef entity) {
        statement.bindLong(1, entity.watchlistId);
        if (entity.coinId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.coinId);
        }
        statement.bindLong(3, entity.sortOrder);
        final Long _tmp = Converters.fromDate(entity.addedAt);
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, _tmp);
        }
      }
    };
    this.__deletionAdapterOfWatchlistEntity = new EntityDeletionOrUpdateAdapter<WatchlistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `watchlists` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WatchlistEntity entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfWatchlistEntity = new EntityDeletionOrUpdateAdapter<WatchlistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `watchlists` SET `id` = ?,`name` = ?,`sortOrder` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WatchlistEntity entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        statement.bindLong(3, entity.sortOrder);
        final Long _tmp = Converters.fromDate(entity.createdAt);
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, _tmp);
        }
        statement.bindLong(5, entity.id);
      }
    };
    this.__preparedStmtOfRemoveCoin = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM watchlist_coins WHERE watchlistId = ? AND coinId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCoinOrder = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE watchlist_coins SET sortOrder = ? WHERE watchlistId = ? AND coinId = ?";
        return _query;
      }
    };
  }

  @Override
  public long insertWatchlist(final WatchlistEntity watchlist) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfWatchlistEntity.insertAndReturnId(watchlist);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void addCoin(final WatchlistCoinCrossRef crossRef) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfWatchlistCoinCrossRef.insert(crossRef);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteWatchlist(final WatchlistEntity watchlist) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfWatchlistEntity.handle(watchlist);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateWatchlist(final WatchlistEntity watchlist) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfWatchlistEntity.handle(watchlist);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long ensureDefaultWatchlist() {
    __db.beginTransaction();
    try {
      final long _result;
      _result = WatchlistDao.super.ensureDefaultWatchlist();
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void removeCoin(final long watchlistId, final String coinId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfRemoveCoin.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, watchlistId);
    _argIndex = 2;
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
      __preparedStmtOfRemoveCoin.release(_stmt);
    }
  }

  @Override
  public void updateCoinOrder(final long watchlistId, final String coinId, final int sortOrder) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCoinOrder.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, sortOrder);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, watchlistId);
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
      __preparedStmtOfUpdateCoinOrder.release(_stmt);
    }
  }

  @Override
  public LiveData<List<WatchlistEntity>> observeWatchlists() {
    final String _sql = "SELECT `watchlists`.`id` AS `id`, `watchlists`.`name` AS `name`, `watchlists`.`sortOrder` AS `sortOrder`, `watchlists`.`createdAt` AS `createdAt` FROM watchlists ORDER BY sortOrder ASC, name COLLATE NOCASE ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"watchlists"}, false, new Callable<List<WatchlistEntity>>() {
      @Override
      @Nullable
      public List<WatchlistEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfName = 1;
          final int _cursorIndexOfSortOrder = 2;
          final int _cursorIndexOfCreatedAt = 3;
          final List<WatchlistEntity> _result = new ArrayList<WatchlistEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WatchlistEntity _item;
            _item = new WatchlistEntity();
            _item.id = _cursor.getLong(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            _item.sortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            _item.createdAt = Converters.toDate(_tmp);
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
  public List<WatchlistEntity> getWatchlistsNow() {
    final String _sql = "SELECT `watchlists`.`id` AS `id`, `watchlists`.`name` AS `name`, `watchlists`.`sortOrder` AS `sortOrder`, `watchlists`.`createdAt` AS `createdAt` FROM watchlists ORDER BY sortOrder ASC, name COLLATE NOCASE ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfName = 1;
      final int _cursorIndexOfSortOrder = 2;
      final int _cursorIndexOfCreatedAt = 3;
      final List<WatchlistEntity> _result = new ArrayList<WatchlistEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final WatchlistEntity _item;
        _item = new WatchlistEntity();
        _item.id = _cursor.getLong(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfName)) {
          _item.name = null;
        } else {
          _item.name = _cursor.getString(_cursorIndexOfName);
        }
        _item.sortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
        }
        _item.createdAt = Converters.toDate(_tmp);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public WatchlistEntity getWatchlist(final long watchlistId) {
    final String _sql = "SELECT * FROM watchlists WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, watchlistId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
      final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
      final WatchlistEntity _result;
      if (_cursor.moveToFirst()) {
        _result = new WatchlistEntity();
        _result.id = _cursor.getLong(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfName)) {
          _result.name = null;
        } else {
          _result.name = _cursor.getString(_cursorIndexOfName);
        }
        _result.sortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
        final Long _tmp;
        if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
        }
        _result.createdAt = Converters.toDate(_tmp);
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
  public LiveData<List<CoinEntity>> observeCoins(final long watchlistId) {
    final String _sql = "SELECT coins.* FROM coins INNER JOIN watchlist_coins ON coins.id = watchlist_coins.coinId WHERE watchlist_coins.watchlistId = ? ORDER BY watchlist_coins.sortOrder ASC, coins.marketCapRank ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, watchlistId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"coins",
        "watchlist_coins"}, false, new Callable<List<CoinEntity>>() {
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
  public int countCoins(final long watchlistId) {
    final String _sql = "SELECT COUNT(*) FROM watchlist_coins WHERE watchlistId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, watchlistId);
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
