package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(
        tableName = "alerts",
        foreignKeys = @ForeignKey(
                entity = CoinEntity.class,
                parentColumns = "id",
                childColumns = "coinId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("coinId")
)
public class AlertEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @NonNull
    public String coinId;
    public double targetPrice;
    public boolean aboveTarget;
    public boolean enabled;
    public Date createdAt;

    public AlertEntity() {
        this.coinId = "";
        this.enabled = true;
        this.createdAt = new Date();
    }

    @Ignore
    public AlertEntity(@NonNull String coinId, double targetPrice, boolean aboveTarget) {
        this.coinId = coinId;
        this.targetPrice = targetPrice;
        this.aboveTarget = aboveTarget;
        this.enabled = true;
        this.createdAt = new Date();
    }
}
