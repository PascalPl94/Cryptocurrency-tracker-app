package com.example.cryptotracker.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.cryptotracker.data.local.entity.PricePointEntity;

import java.util.List;

@Dao
public interface PriceHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsertAll(List<PricePointEntity> points);

    @Query("SELECT * FROM price_points WHERE coinId = :coinId AND range = :range ORDER BY timestamp ASC")
    LiveData<List<PricePointEntity>> observeHistory(String coinId, String range);

    @Query("DELETE FROM price_points WHERE coinId = :coinId AND range = :range AND timestamp < :before")
    void pruneOlderThan(String coinId, String range, long before);
}
