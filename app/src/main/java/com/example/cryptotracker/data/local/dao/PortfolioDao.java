package com.example.cryptotracker.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.cryptotracker.data.local.entity.PortfolioAssetEntity;

import java.util.List;

@Dao
public interface PortfolioDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(PortfolioAssetEntity asset);

    @Query("SELECT * FROM portfolio_assets ORDER BY updatedAt DESC")
    LiveData<List<PortfolioAssetEntity>> observeAssets();

    @Query("SELECT * FROM portfolio_assets WHERE coinId = :coinId LIMIT 1")
    PortfolioAssetEntity getAssetForCoin(String coinId);

    @Query("UPDATE portfolio_assets SET quantity = quantity + :quantity, updatedAt = :updatedAt WHERE coinId = :coinId")
    void increaseQuantity(String coinId, double quantity, long updatedAt);
}
