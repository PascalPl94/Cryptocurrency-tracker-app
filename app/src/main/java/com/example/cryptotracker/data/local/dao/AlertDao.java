package com.example.cryptotracker.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.cryptotracker.data.local.entity.AlertEntity;

import java.util.List;

@Dao
public interface AlertDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(AlertEntity alert);

    @Query("SELECT * FROM alerts WHERE enabled = 1 ORDER BY createdAt DESC")
    LiveData<List<AlertEntity>> observeEnabledAlerts();

    @Query("UPDATE alerts SET enabled = :enabled WHERE id = :alertId")
    void setEnabled(long alertId, boolean enabled);
}
