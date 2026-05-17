package com.example.cryptotracker.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.example.cryptotracker.data.local.dao.AlertDao;
import com.example.cryptotracker.data.local.dao.AlertDao_Impl;
import com.example.cryptotracker.data.local.dao.CoinDao;
import com.example.cryptotracker.data.local.dao.CoinDao_Impl;
import com.example.cryptotracker.data.local.dao.PortfolioDao;
import com.example.cryptotracker.data.local.dao.PortfolioDao_Impl;
import com.example.cryptotracker.data.local.dao.PriceHistoryDao;
import com.example.cryptotracker.data.local.dao.PriceHistoryDao_Impl;
import com.example.cryptotracker.data.local.dao.WatchlistDao;
import com.example.cryptotracker.data.local.dao.WatchlistDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile CoinDao _coinDao;

  private volatile WatchlistDao _watchlistDao;

  private volatile PortfolioDao _portfolioDao;

  private volatile AlertDao _alertDao;

  private volatile PriceHistoryDao _priceHistoryDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `coins` (`id` TEXT NOT NULL, `name` TEXT, `symbol` TEXT, `imageUrl` TEXT, `currentPrice` REAL NOT NULL, `marketCap` REAL NOT NULL, `totalVolume` REAL NOT NULL, `high24h` REAL NOT NULL, `low24h` REAL NOT NULL, `priceChangePercentage24h` REAL NOT NULL, `marketCapChangePercentage24h` REAL NOT NULL, `circulatingSupply` REAL NOT NULL, `totalSupply` REAL NOT NULL, `maxSupply` REAL NOT NULL, `ath` REAL NOT NULL, `atl` REAL NOT NULL, `marketCapRank` INTEGER NOT NULL, `description` TEXT, `trending` INTEGER NOT NULL, `sparkline` TEXT, `lastUpdated` INTEGER, PRIMARY KEY(`id`))");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_coins_symbol` ON `coins` (`symbol`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_coins_marketCapRank` ON `coins` (`marketCapRank`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_coins_priceChangePercentage24h` ON `coins` (`priceChangePercentage24h`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `watchlists` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `sortOrder` INTEGER NOT NULL, `createdAt` INTEGER)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_watchlists_name` ON `watchlists` (`name`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `watchlist_coins` (`watchlistId` INTEGER NOT NULL, `coinId` TEXT NOT NULL, `sortOrder` INTEGER NOT NULL, `addedAt` INTEGER, PRIMARY KEY(`watchlistId`, `coinId`), FOREIGN KEY(`watchlistId`) REFERENCES `watchlists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_watchlist_coins_watchlistId` ON `watchlist_coins` (`watchlistId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_watchlist_coins_coinId` ON `watchlist_coins` (`coinId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio_assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `coinId` TEXT NOT NULL, `quantity` REAL NOT NULL, `averageBuyPrice` REAL NOT NULL, `notes` TEXT, `createdAt` INTEGER, `updatedAt` INTEGER, FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_portfolio_assets_coinId` ON `portfolio_assets` (`coinId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `alerts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `coinId` TEXT NOT NULL, `targetPrice` REAL NOT NULL, `aboveTarget` INTEGER NOT NULL, `enabled` INTEGER NOT NULL, `createdAt` INTEGER, FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_alerts_coinId` ON `alerts` (`coinId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `price_points` (`coinId` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `range` TEXT NOT NULL, `price` REAL NOT NULL, PRIMARY KEY(`coinId`, `timestamp`, `range`), FOREIGN KEY(`coinId`) REFERENCES `coins`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_price_points_coinId_timestamp` ON `price_points` (`coinId`, `timestamp`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_price_points_range` ON `price_points` (`range`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1d514cb3956edb42d490190309d36b0c')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `coins`");
        db.execSQL("DROP TABLE IF EXISTS `watchlists`");
        db.execSQL("DROP TABLE IF EXISTS `watchlist_coins`");
        db.execSQL("DROP TABLE IF EXISTS `portfolio_assets`");
        db.execSQL("DROP TABLE IF EXISTS `alerts`");
        db.execSQL("DROP TABLE IF EXISTS `price_points`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsCoins = new HashMap<String, TableInfo.Column>(21);
        _columnsCoins.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("symbol", new TableInfo.Column("symbol", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("currentPrice", new TableInfo.Column("currentPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("marketCap", new TableInfo.Column("marketCap", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("totalVolume", new TableInfo.Column("totalVolume", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("high24h", new TableInfo.Column("high24h", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("low24h", new TableInfo.Column("low24h", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("priceChangePercentage24h", new TableInfo.Column("priceChangePercentage24h", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("marketCapChangePercentage24h", new TableInfo.Column("marketCapChangePercentage24h", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("circulatingSupply", new TableInfo.Column("circulatingSupply", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("totalSupply", new TableInfo.Column("totalSupply", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("maxSupply", new TableInfo.Column("maxSupply", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("ath", new TableInfo.Column("ath", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("atl", new TableInfo.Column("atl", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("marketCapRank", new TableInfo.Column("marketCapRank", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("trending", new TableInfo.Column("trending", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("sparkline", new TableInfo.Column("sparkline", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCoins.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCoins = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCoins = new HashSet<TableInfo.Index>(3);
        _indicesCoins.add(new TableInfo.Index("index_coins_symbol", false, Arrays.asList("symbol"), Arrays.asList("ASC")));
        _indicesCoins.add(new TableInfo.Index("index_coins_marketCapRank", false, Arrays.asList("marketCapRank"), Arrays.asList("ASC")));
        _indicesCoins.add(new TableInfo.Index("index_coins_priceChangePercentage24h", false, Arrays.asList("priceChangePercentage24h"), Arrays.asList("ASC")));
        final TableInfo _infoCoins = new TableInfo("coins", _columnsCoins, _foreignKeysCoins, _indicesCoins);
        final TableInfo _existingCoins = TableInfo.read(db, "coins");
        if (!_infoCoins.equals(_existingCoins)) {
          return new RoomOpenHelper.ValidationResult(false, "coins(com.example.cryptotracker.data.local.entity.CoinEntity).\n"
                  + " Expected:\n" + _infoCoins + "\n"
                  + " Found:\n" + _existingCoins);
        }
        final HashMap<String, TableInfo.Column> _columnsWatchlists = new HashMap<String, TableInfo.Column>(4);
        _columnsWatchlists.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlists.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlists.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlists.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWatchlists = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWatchlists = new HashSet<TableInfo.Index>(1);
        _indicesWatchlists.add(new TableInfo.Index("index_watchlists_name", true, Arrays.asList("name"), Arrays.asList("ASC")));
        final TableInfo _infoWatchlists = new TableInfo("watchlists", _columnsWatchlists, _foreignKeysWatchlists, _indicesWatchlists);
        final TableInfo _existingWatchlists = TableInfo.read(db, "watchlists");
        if (!_infoWatchlists.equals(_existingWatchlists)) {
          return new RoomOpenHelper.ValidationResult(false, "watchlists(com.example.cryptotracker.data.local.entity.WatchlistEntity).\n"
                  + " Expected:\n" + _infoWatchlists + "\n"
                  + " Found:\n" + _existingWatchlists);
        }
        final HashMap<String, TableInfo.Column> _columnsWatchlistCoins = new HashMap<String, TableInfo.Column>(4);
        _columnsWatchlistCoins.put("watchlistId", new TableInfo.Column("watchlistId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistCoins.put("coinId", new TableInfo.Column("coinId", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistCoins.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistCoins.put("addedAt", new TableInfo.Column("addedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWatchlistCoins = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysWatchlistCoins.add(new TableInfo.ForeignKey("watchlists", "CASCADE", "NO ACTION", Arrays.asList("watchlistId"), Arrays.asList("id")));
        _foreignKeysWatchlistCoins.add(new TableInfo.ForeignKey("coins", "CASCADE", "NO ACTION", Arrays.asList("coinId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesWatchlistCoins = new HashSet<TableInfo.Index>(2);
        _indicesWatchlistCoins.add(new TableInfo.Index("index_watchlist_coins_watchlistId", false, Arrays.asList("watchlistId"), Arrays.asList("ASC")));
        _indicesWatchlistCoins.add(new TableInfo.Index("index_watchlist_coins_coinId", false, Arrays.asList("coinId"), Arrays.asList("ASC")));
        final TableInfo _infoWatchlistCoins = new TableInfo("watchlist_coins", _columnsWatchlistCoins, _foreignKeysWatchlistCoins, _indicesWatchlistCoins);
        final TableInfo _existingWatchlistCoins = TableInfo.read(db, "watchlist_coins");
        if (!_infoWatchlistCoins.equals(_existingWatchlistCoins)) {
          return new RoomOpenHelper.ValidationResult(false, "watchlist_coins(com.example.cryptotracker.data.local.entity.WatchlistCoinCrossRef).\n"
                  + " Expected:\n" + _infoWatchlistCoins + "\n"
                  + " Found:\n" + _existingWatchlistCoins);
        }
        final HashMap<String, TableInfo.Column> _columnsPortfolioAssets = new HashMap<String, TableInfo.Column>(7);
        _columnsPortfolioAssets.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("coinId", new TableInfo.Column("coinId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("quantity", new TableInfo.Column("quantity", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("averageBuyPrice", new TableInfo.Column("averageBuyPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolioAssets.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolioAssets = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPortfolioAssets.add(new TableInfo.ForeignKey("coins", "CASCADE", "NO ACTION", Arrays.asList("coinId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPortfolioAssets = new HashSet<TableInfo.Index>(1);
        _indicesPortfolioAssets.add(new TableInfo.Index("index_portfolio_assets_coinId", true, Arrays.asList("coinId"), Arrays.asList("ASC")));
        final TableInfo _infoPortfolioAssets = new TableInfo("portfolio_assets", _columnsPortfolioAssets, _foreignKeysPortfolioAssets, _indicesPortfolioAssets);
        final TableInfo _existingPortfolioAssets = TableInfo.read(db, "portfolio_assets");
        if (!_infoPortfolioAssets.equals(_existingPortfolioAssets)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio_assets(com.example.cryptotracker.data.local.entity.PortfolioAssetEntity).\n"
                  + " Expected:\n" + _infoPortfolioAssets + "\n"
                  + " Found:\n" + _existingPortfolioAssets);
        }
        final HashMap<String, TableInfo.Column> _columnsAlerts = new HashMap<String, TableInfo.Column>(6);
        _columnsAlerts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAlerts.put("coinId", new TableInfo.Column("coinId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAlerts.put("targetPrice", new TableInfo.Column("targetPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAlerts.put("aboveTarget", new TableInfo.Column("aboveTarget", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAlerts.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAlerts.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAlerts = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysAlerts.add(new TableInfo.ForeignKey("coins", "CASCADE", "NO ACTION", Arrays.asList("coinId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesAlerts = new HashSet<TableInfo.Index>(1);
        _indicesAlerts.add(new TableInfo.Index("index_alerts_coinId", false, Arrays.asList("coinId"), Arrays.asList("ASC")));
        final TableInfo _infoAlerts = new TableInfo("alerts", _columnsAlerts, _foreignKeysAlerts, _indicesAlerts);
        final TableInfo _existingAlerts = TableInfo.read(db, "alerts");
        if (!_infoAlerts.equals(_existingAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "alerts(com.example.cryptotracker.data.local.entity.AlertEntity).\n"
                  + " Expected:\n" + _infoAlerts + "\n"
                  + " Found:\n" + _existingAlerts);
        }
        final HashMap<String, TableInfo.Column> _columnsPricePoints = new HashMap<String, TableInfo.Column>(4);
        _columnsPricePoints.put("coinId", new TableInfo.Column("coinId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPricePoints.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPricePoints.put("range", new TableInfo.Column("range", "TEXT", true, 3, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPricePoints.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPricePoints = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPricePoints.add(new TableInfo.ForeignKey("coins", "CASCADE", "NO ACTION", Arrays.asList("coinId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPricePoints = new HashSet<TableInfo.Index>(2);
        _indicesPricePoints.add(new TableInfo.Index("index_price_points_coinId_timestamp", false, Arrays.asList("coinId", "timestamp"), Arrays.asList("ASC", "ASC")));
        _indicesPricePoints.add(new TableInfo.Index("index_price_points_range", false, Arrays.asList("range"), Arrays.asList("ASC")));
        final TableInfo _infoPricePoints = new TableInfo("price_points", _columnsPricePoints, _foreignKeysPricePoints, _indicesPricePoints);
        final TableInfo _existingPricePoints = TableInfo.read(db, "price_points");
        if (!_infoPricePoints.equals(_existingPricePoints)) {
          return new RoomOpenHelper.ValidationResult(false, "price_points(com.example.cryptotracker.data.local.entity.PricePointEntity).\n"
                  + " Expected:\n" + _infoPricePoints + "\n"
                  + " Found:\n" + _existingPricePoints);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "1d514cb3956edb42d490190309d36b0c", "696b1732b026954db335ca9ce1bf80a6");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "coins","watchlists","watchlist_coins","portfolio_assets","alerts","price_points");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `coins`");
      _db.execSQL("DELETE FROM `watchlists`");
      _db.execSQL("DELETE FROM `watchlist_coins`");
      _db.execSQL("DELETE FROM `portfolio_assets`");
      _db.execSQL("DELETE FROM `alerts`");
      _db.execSQL("DELETE FROM `price_points`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(CoinDao.class, CoinDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WatchlistDao.class, WatchlistDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PortfolioDao.class, PortfolioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AlertDao.class, AlertDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PriceHistoryDao.class, PriceHistoryDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public CoinDao coinDao() {
    if (_coinDao != null) {
      return _coinDao;
    } else {
      synchronized(this) {
        if(_coinDao == null) {
          _coinDao = new CoinDao_Impl(this);
        }
        return _coinDao;
      }
    }
  }

  @Override
  public WatchlistDao watchlistDao() {
    if (_watchlistDao != null) {
      return _watchlistDao;
    } else {
      synchronized(this) {
        if(_watchlistDao == null) {
          _watchlistDao = new WatchlistDao_Impl(this);
        }
        return _watchlistDao;
      }
    }
  }

  @Override
  public PortfolioDao portfolioDao() {
    if (_portfolioDao != null) {
      return _portfolioDao;
    } else {
      synchronized(this) {
        if(_portfolioDao == null) {
          _portfolioDao = new PortfolioDao_Impl(this);
        }
        return _portfolioDao;
      }
    }
  }

  @Override
  public AlertDao alertDao() {
    if (_alertDao != null) {
      return _alertDao;
    } else {
      synchronized(this) {
        if(_alertDao == null) {
          _alertDao = new AlertDao_Impl(this);
        }
        return _alertDao;
      }
    }
  }

  @Override
  public PriceHistoryDao priceHistoryDao() {
    if (_priceHistoryDao != null) {
      return _priceHistoryDao;
    } else {
      synchronized(this) {
        if(_priceHistoryDao == null) {
          _priceHistoryDao = new PriceHistoryDao_Impl(this);
        }
        return _priceHistoryDao;
      }
    }
  }
}
