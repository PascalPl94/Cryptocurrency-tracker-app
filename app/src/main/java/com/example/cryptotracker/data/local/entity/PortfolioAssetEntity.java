package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(
        tableName = "portfolio_assets",
        foreignKeys = @ForeignKey(
                entity = CoinEntity.class,
                parentColumns = "id",
                childColumns = "coinId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index(value = "coinId", unique = true)
)
public class PortfolioAssetEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @NonNull
    public String coinId;
    public double quantity;
    public double averageBuyPrice;
    public String notes;
    public Date createdAt;
    public Date updatedAt;

    public PortfolioAssetEntity() {
        this.coinId = "";
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    @Ignore
    public PortfolioAssetEntity(@NonNull String coinId, double quantity, double averageBuyPrice) {
        this.coinId = coinId;
        this.quantity = quantity;
        this.averageBuyPrice = averageBuyPrice;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }
}
