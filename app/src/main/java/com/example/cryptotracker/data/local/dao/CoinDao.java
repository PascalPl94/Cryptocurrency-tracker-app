package com.example.cryptotracker.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.cryptotracker.data.local.entity.CoinEntity;

import java.util.List;

@Dao
public interface CoinDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsertAll(List<CoinEntity> coins);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsert(CoinEntity coin);

    @Update
    void update(CoinEntity coin);

    @Query("SELECT * FROM coins ORDER BY marketCapRank ASC LIMIT :limit")
    LiveData<List<CoinEntity>> topCoins(int limit);

    @Query("SELECT * FROM coins WHERE trending = 1 ORDER BY marketCapRank ASC LIMIT :limit")
    LiveData<List<CoinEntity>> trendingCoins(int limit);

    @Query("SELECT * FROM coins ORDER BY priceChangePercentage24h DESC LIMIT :limit")
    LiveData<List<CoinEntity>> gainers(int limit);

    @Query("SELECT * FROM coins ORDER BY priceChangePercentage24h ASC LIMIT :limit")
    LiveData<List<CoinEntity>> losers(int limit);

    @Query("SELECT * FROM coins WHERE id = :coinId LIMIT 1")
    LiveData<CoinEntity> observeCoin(String coinId);

    @Query("SELECT * FROM coins WHERE id = :coinId LIMIT 1")
    CoinEntity getCoin(String coinId);

    @Query(
            "SELECT * FROM coins " +
                    "WHERE (:query = '' OR name LIKE '%' || :query || '%' OR symbol LIKE '%' || :query || '%') " +
                    "AND currentPrice >= :minPrice AND currentPrice <= :maxPrice " +
                    "ORDER BY " +
                    "CASE WHEN :sort = 'rank' THEN marketCapRank END ASC, " +
                    "CASE WHEN :sort = 'price_desc' THEN currentPrice END DESC, " +
                    "CASE WHEN :sort = 'change_desc' THEN priceChangePercentage24h END DESC, " +
                    "name COLLATE NOCASE ASC"
    )
    LiveData<List<CoinEntity>> search(String query, double minPrice, double maxPrice, String sort);

    @Query(
            "SELECT * FROM coins " +
                    "WHERE (:query = '' OR name LIKE '%' || :query || '%' OR symbol LIKE '%' || :query || '%') " +
                    "AND currentPrice >= :minPrice AND currentPrice <= :maxPrice " +
                    "ORDER BY " +
                    "CASE WHEN :sort = 'rank' THEN marketCapRank END ASC, " +
                    "CASE WHEN :sort = 'price_desc' THEN currentPrice END DESC, " +
                    "CASE WHEN :sort = 'change_desc' THEN priceChangePercentage24h END DESC, " +
                    "name COLLATE NOCASE ASC LIMIT :limit"
    )
    List<CoinEntity> searchNow(String query, double minPrice, double maxPrice, String sort, int limit);

    @Query("UPDATE coins SET trending = 0")
    void clearTrending();

    @Query("UPDATE coins SET trending = 1 WHERE id IN (:coinIds)")
    void markTrending(List<String> coinIds);

    @Transaction
    default void replaceTrending(List<String> coinIds) {
        clearTrending();
        if (coinIds != null && !coinIds.isEmpty()) {
            markTrending(coinIds);
        }
    }
}
