package com.example.cryptotracker.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.WatchlistCoinCrossRef;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;

import java.util.List;

@Dao
public interface WatchlistDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insertWatchlist(WatchlistEntity watchlist);

    @Update
    void updateWatchlist(WatchlistEntity watchlist);

    @Delete
    void deleteWatchlist(WatchlistEntity watchlist);

    @Query("SELECT * FROM watchlists ORDER BY sortOrder ASC, name COLLATE NOCASE ASC")
    LiveData<List<WatchlistEntity>> observeWatchlists();

    @Query("SELECT * FROM watchlists ORDER BY sortOrder ASC, name COLLATE NOCASE ASC")
    List<WatchlistEntity> getWatchlistsNow();

    @Query("SELECT * FROM watchlists WHERE id = :watchlistId LIMIT 1")
    WatchlistEntity getWatchlist(long watchlistId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addCoin(WatchlistCoinCrossRef crossRef);

    @Query("DELETE FROM watchlist_coins WHERE watchlistId = :watchlistId AND coinId = :coinId")
    void removeCoin(long watchlistId, String coinId);

    @Query(
            "SELECT coins.* FROM coins " +
                    "INNER JOIN watchlist_coins ON coins.id = watchlist_coins.coinId " +
                    "WHERE watchlist_coins.watchlistId = :watchlistId " +
                    "ORDER BY watchlist_coins.sortOrder ASC, coins.marketCapRank ASC"
    )
    LiveData<List<CoinEntity>> observeCoins(long watchlistId);

    @Query("SELECT COUNT(*) FROM watchlist_coins WHERE watchlistId = :watchlistId")
    int countCoins(long watchlistId);

    @Query("UPDATE watchlist_coins SET sortOrder = :sortOrder WHERE watchlistId = :watchlistId AND coinId = :coinId")
    void updateCoinOrder(long watchlistId, String coinId, int sortOrder);

    @Transaction
    default long ensureDefaultWatchlist() {
        List<WatchlistEntity> existing = getWatchlistsNow();
        if (existing != null && !existing.isEmpty()) {
            return existing.get(0).id;
        }
        return insertWatchlist(new WatchlistEntity("Favorites", 0));
    }
}
