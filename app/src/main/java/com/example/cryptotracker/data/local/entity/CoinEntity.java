package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity(
        tableName = "coins",
        indices = {
                @Index(value = "symbol"),
                @Index(value = "marketCapRank"),
                @Index(value = "priceChangePercentage24h")
        }
)
public class CoinEntity {
    @PrimaryKey
    @NonNull
    public String id;
    public String name;
    public String symbol;
    public String imageUrl;
    public double currentPrice;
    public double marketCap;
    public double totalVolume;
    public double high24h;
    public double low24h;
    public double priceChangePercentage24h;
    public double marketCapChangePercentage24h;
    public double circulatingSupply;
    public double totalSupply;
    public double maxSupply;
    public double ath;
    public double atl;
    public int marketCapRank;
    public String description;
    public boolean trending;
    public List<Double> sparkline;
    public Date lastUpdated;

    public CoinEntity() {
        this.id = "";
        this.sparkline = new ArrayList<>();
        this.lastUpdated = new Date();
    }

    @Ignore
    public CoinEntity(@NonNull String id) {
        this.id = id;
        this.sparkline = new ArrayList<>();
        this.lastUpdated = new Date();
    }
}
