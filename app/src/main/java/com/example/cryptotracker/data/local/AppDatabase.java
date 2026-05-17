package com.example.cryptotracker.data.local;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.cryptotracker.data.local.dao.AlertDao;
import com.example.cryptotracker.data.local.dao.CoinDao;
import com.example.cryptotracker.data.local.dao.PortfolioDao;
import com.example.cryptotracker.data.local.dao.PriceHistoryDao;
import com.example.cryptotracker.data.local.dao.WatchlistDao;
import com.example.cryptotracker.data.local.entity.AlertEntity;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.PortfolioAssetEntity;
import com.example.cryptotracker.data.local.entity.PricePointEntity;
import com.example.cryptotracker.data.local.entity.WatchlistCoinCrossRef;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;

@Database(
        entities = {
                CoinEntity.class,
                WatchlistEntity.class,
                WatchlistCoinCrossRef.class,
                PortfolioAssetEntity.class,
                AlertEntity.class,
                PricePointEntity.class
        },
        version = 2,
        exportSchema = true
)
@TypeConverters(Converters.class)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase instance;

    public abstract CoinDao coinDao();

    public abstract WatchlistDao watchlistDao();

    public abstract PortfolioDao portfolioDao();

    public abstract AlertDao alertDao();

    public abstract PriceHistoryDao priceHistoryDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "cryptotracker.db"
                            )
                            .addMigrations(MIGRATION_1_2)
                            .fallbackToDestructiveMigrationOnDowngrade()
                            .build();
                }
            }
        }
        return instance;
    }

    public static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS `alerts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `coinId` TEXT NOT NULL, `targetPrice` REAL NOT NULL, `aboveTarget` INTEGER NOT NULL, `enabled` INTEGER NOT NULL, `createdAt` INTEGER, FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE)");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_alerts_coinId` ON `alerts` (`coinId`)");
            database.execSQL("CREATE TABLE IF NOT EXISTS `price_points` (`coinId` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `range` TEXT NOT NULL, `price` REAL NOT NULL, PRIMARY KEY(`coinId`, `timestamp`, `range`), FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE)");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_price_points_coinId_timestamp` ON `price_points` (`coinId`, `timestamp`)");
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_price_points_range` ON `price_points` (`range`)");
        }
    };
}
