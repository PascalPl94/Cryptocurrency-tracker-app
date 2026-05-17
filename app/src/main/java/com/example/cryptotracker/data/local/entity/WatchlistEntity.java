package com.example.cryptotracker.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(tableName = "watchlists", indices = @Index(value = "name", unique = true))
public class WatchlistEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;
    @NonNull
    public String name;
    public int sortOrder;
    public Date createdAt;

    public WatchlistEntity() {
        this.name = "";
        this.createdAt = new Date();
    }

    @Ignore
    public WatchlistEntity(@NonNull String name, int sortOrder) {
        this.name = name;
        this.sortOrder = sortOrder;
        this.createdAt = new Date();
    }
}
