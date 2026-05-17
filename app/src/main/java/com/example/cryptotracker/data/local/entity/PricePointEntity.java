package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.Ignore;

@Entity(
        tableName = "price_points",
        primaryKeys = {"coinId", "timestamp", "range"},
        foreignKeys = @ForeignKey(
                entity = CoinEntity.class,
                parentColumns = "id",
                childColumns = "coinId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {
                @Index(value = {"coinId", "timestamp"}),
                @Index("range")
        }
)
public class PricePointEntity {
    @NonNull
    public String coinId;
    public long timestamp;
    @NonNull
    public String range;
    public double price;

    public PricePointEntity() {
        this.coinId = "";
        this.range = "";
    }

    @Ignore
    public PricePointEntity(@NonNull String coinId, long timestamp, @NonNull String range, double price) {
        this.coinId = coinId;
        this.timestamp = timestamp;
        this.range = range;
        this.price = price;
    }
}
