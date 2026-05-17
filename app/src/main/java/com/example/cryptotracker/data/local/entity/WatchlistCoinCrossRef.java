package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.Ignore;

import java.util.Date;

@Entity(
        tableName = "watchlist_coins",
        primaryKeys = {"watchlistId", "coinId"},
        foreignKeys = {
                @ForeignKey(
                        entity = WatchlistEntity.class,
                        parentColumns = "id",
                        childColumns = "watchlistId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = CoinEntity.class,
                        parentColumns = "id",
                        childColumns = "coinId",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index("watchlistId"),
                @Index("coinId")
        }
)
public class WatchlistCoinCrossRef {
    public long watchlistId;
    @NonNull
    public String coinId;
    public int sortOrder;
    public Date addedAt;

    public WatchlistCoinCrossRef() {
        this.coinId = "";
        this.addedAt = new Date();
    }

    @Ignore
    public WatchlistCoinCrossRef(long watchlistId, @NonNull String coinId, int sortOrder) {
        this.watchlistId = watchlistId;
        this.coinId = coinId;
        this.sortOrder = sortOrder;
        this.addedAt = new Date();
    }
}
