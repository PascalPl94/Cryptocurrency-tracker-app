package com.example.cryptotracker.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.cryptotracker.data.api.ApiClient;
import com.example.cryptotracker.data.api.ApiException;
import com.example.cryptotracker.data.api.CoinGeckoApi;
import com.example.cryptotracker.data.api.NetworkMonitor;
import com.example.cryptotracker.data.local.AppDatabase;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.PortfolioAssetEntity;
import com.example.cryptotracker.data.local.entity.PricePointEntity;
import com.example.cryptotracker.data.local.entity.WatchlistCoinCrossRef;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;
import com.example.cryptotracker.data.model.CoinDetailsResponse;
import com.example.cryptotracker.data.model.CoinMarketResponse;
import com.example.cryptotracker.data.model.MarketChartResponse;
import com.example.cryptotracker.data.model.SearchResponse;
import com.example.cryptotracker.data.model.TrendingResponse;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import retrofit2.Response;

public class CryptoRepository {
    public static final String CATEGORY_TOP = "top";
    public static final String CATEGORY_TRENDING = "trending";
    public static final String CATEGORY_GAINERS = "gainers";
    public static final String CATEGORY_LOSERS = "losers";
    public static final String SORT_RANK = "rank";
    public static final String SORT_PRICE_DESC = "price_desc";
    public static final String SORT_CHANGE_DESC = "change_desc";

    private static volatile CryptoRepository instance;

    private final AppDatabase database;
    private final CoinGeckoApi api;
    private final NetworkMonitor networkMonitor;
    private final AppExecutors executors = new AppExecutors();
    private final MutableLiveData<OperationState> marketState = new MutableLiveData<>(OperationState.idle());
    private final MutableLiveData<OperationState> searchState = new MutableLiveData<>(OperationState.idle());
    private final MutableLiveData<OperationState> detailState = new MutableLiveData<>(OperationState.idle());

    private CryptoRepository(Context context) {
        Context appContext = context.getApplicationContext();
        database = AppDatabase.getInstance(appContext);
        api = ApiClient.create(appContext);
        networkMonitor = new NetworkMonitor(appContext);
        executors.diskIo().execute(() -> database.watchlistDao().ensureDefaultWatchlist());
    }

    public static CryptoRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (CryptoRepository.class) {
                if (instance == null) {
                    instance = new CryptoRepository(context);
                }
            }
        }
        return instance;
    }

    public LiveData<OperationState> marketState() {
        return marketState;
    }

    public LiveData<OperationState> searchState() {
        return searchState;
    }

    public LiveData<OperationState> detailState() {
        return detailState;
    }

    public LiveData<List<CoinEntity>> observeMarket(String category) {
        switch (category) {
            case CATEGORY_TRENDING:
                return database.coinDao().trendingCoins(100);
            case CATEGORY_GAINERS:
                return database.coinDao().gainers(100);
            case CATEGORY_LOSERS:
                return database.coinDao().losers(100);
            case CATEGORY_TOP:
            default:
                return database.coinDao().topCoins(100);
        }
    }

    public LiveData<List<CoinEntity>> searchCoins(String query, double minPrice, double maxPrice, String sort) {
        return database.coinDao().search(sanitizeQuery(query), minPrice, maxPrice, sort);
    }

    public LiveData<CoinEntity> observeCoin(String coinId) {
        return database.coinDao().observeCoin(coinId);
    }

    public LiveData<List<PricePointEntity>> observePriceHistory(String coinId, String range) {
        return database.priceHistoryDao().observeHistory(coinId, range);
    }

    public LiveData<List<WatchlistEntity>> observeWatchlists() {
        return database.watchlistDao().observeWatchlists();
    }

    public LiveData<List<CoinEntity>> observeWatchlistCoins(long watchlistId) {
        return database.watchlistDao().observeCoins(watchlistId);
    }

    public void refreshMarket(String category) {
        marketState.postValue(OperationState.loading());
        executors.networkIo().execute(() -> {
            try {
                if (CATEGORY_TRENDING.equals(category)) {
                    refreshTrending();
                } else {
                    refreshRankedMarkets(category);
                }
                marketState.postValue(OperationState.success(!networkMonitor.isOnline()));
            } catch (Exception exception) {
                marketState.postValue(OperationState.error(friendlyError(exception), hasCachedCoins()));
            }
        });
    }

    public void refreshSearch(String query) {
        String safeQuery = sanitizeQuery(query);
        if (safeQuery.length() < 2) {
            searchState.postValue(OperationState.success(true));
            return;
        }
        searchState.postValue(OperationState.loading());
        executors.networkIo().execute(() -> {
            try {
                Response<SearchResponse> response = api.searchCoins(safeQuery).execute();
                SearchResponse body = response.body();
                List<String> ids = new ArrayList<>();
                if (body != null) {
                    for (SearchResponse.SearchCoin coin : body.safeCoins()) {
                        if (coin.id != null && ids.size() < 100) {
                            ids.add(coin.id);
                        }
                    }
                }
                if (!ids.isEmpty()) {
                    List<CoinMarketResponse> markets = fetchMarkets(ids, ids.size());
                    database.coinDao().upsertAll(mapMarketResponses(markets, false));
                }
                searchState.postValue(OperationState.success(!networkMonitor.isOnline()));
            } catch (Exception exception) {
                searchState.postValue(OperationState.error(friendlyError(exception), hasCachedCoins()));
            }
        });
    }

    public void refreshCoinDetails(String coinId) {
        if (coinId == null || coinId.isEmpty()) {
            return;
        }
        detailState.postValue(OperationState.loading());
        executors.networkIo().execute(() -> {
            try {
                Response<CoinDetailsResponse> response = api.getCoinDetails(
                        coinId,
                        false,
                        false,
                        true,
                        false,
                        false,
                        false
                ).execute();
                CoinDetailsResponse body = response.body();
                if (body != null) {
                    CoinEntity existing = database.coinDao().getCoin(coinId);
                    database.coinDao().upsert(mapDetailsResponse(body, existing));
                }
                refreshPriceHistoryNow(coinId, "7", false);
                detailState.postValue(OperationState.success(!networkMonitor.isOnline()));
            } catch (Exception exception) {
                detailState.postValue(OperationState.error(friendlyError(exception), database.coinDao().getCoin(coinId) != null));
            }
        });
    }

    public void refreshPriceHistory(String coinId, String range) {
        detailState.postValue(OperationState.loading());
        executors.networkIo().execute(() -> refreshPriceHistoryNow(coinId, range, true));
    }

    private void refreshPriceHistoryNow(String coinId, String range, boolean updateState) {
        try {
            Response<MarketChartResponse> response = api.getMarketChart(coinId, "usd", range).execute();
            MarketChartResponse body = response.body();
            if (body != null) {
                List<PricePointEntity> points = new ArrayList<>();
                for (List<Double> row : body.safePrices()) {
                    if (row != null && row.size() >= 2 && row.get(0) != null && row.get(1) != null) {
                        points.add(new PricePointEntity(coinId, row.get(0).longValue(), range, row.get(1)));
                    }
                }
                database.priceHistoryDao().upsertAll(points);
                database.priceHistoryDao().pruneOlderThan(coinId, range, System.currentTimeMillis() - daysToMillis(range, 2));
            }
            if (updateState) {
                detailState.postValue(OperationState.success(!networkMonitor.isOnline()));
            }
        } catch (Exception exception) {
            if (updateState) {
                detailState.postValue(OperationState.error(friendlyError(exception), true));
            } else {
                throw new RuntimeException(exception);
            }
        }
    }

    public void createWatchlist(String name) {
        String trimmed = name == null ? "" : name.trim();
        if (trimmed.isEmpty()) {
            return;
        }
        executors.diskIo().execute(() -> {
            List<WatchlistEntity> existing = database.watchlistDao().getWatchlistsNow();
            database.watchlistDao().insertWatchlist(new WatchlistEntity(trimmed, existing == null ? 0 : existing.size()));
        });
    }

    public void addToDefaultWatchlist(String coinId) {
        if (coinId == null || coinId.isEmpty()) {
            return;
        }
        executors.diskIo().execute(() -> {
            long watchlistId = database.watchlistDao().ensureDefaultWatchlist();
            int nextOrder = database.watchlistDao().countCoins(watchlistId);
            database.watchlistDao().addCoin(new WatchlistCoinCrossRef(watchlistId, coinId, nextOrder));
        });
    }

    public void addToWatchlist(long watchlistId, String coinId) {
        if (coinId == null || coinId.isEmpty()) {
            return;
        }
        executors.diskIo().execute(() -> {
            int nextOrder = database.watchlistDao().countCoins(watchlistId);
            database.watchlistDao().addCoin(new WatchlistCoinCrossRef(watchlistId, coinId, nextOrder));
        });
    }

    public void removeFromWatchlist(long watchlistId, String coinId) {
        executors.diskIo().execute(() -> database.watchlistDao().removeCoin(watchlistId, coinId));
    }

    public void reorderWatchlistCoins(long watchlistId, List<CoinEntity> coins) {
        if (coins == null) {
            return;
        }
        executors.diskIo().execute(() -> {
            for (int i = 0; i < coins.size(); i++) {
                database.watchlistDao().updateCoinOrder(watchlistId, coins.get(i).id, i);
            }
        });
    }

    public void addToPortfolio(String coinId) {
        if (coinId == null || coinId.isEmpty()) {
            return;
        }
        executors.diskIo().execute(() -> {
            CoinEntity coin = database.coinDao().getCoin(coinId);
            double price = coin == null ? 0.0 : coin.currentPrice;
            PortfolioAssetEntity existing = database.portfolioDao().getAssetForCoin(coinId);
            if (existing == null) {
                database.portfolioDao().insert(new PortfolioAssetEntity(coinId, 1.0, price));
            } else {
                database.portfolioDao().increaseQuantity(coinId, 1.0, new Date().getTime());
            }
        });
    }

    private void refreshRankedMarkets(String category) throws IOException {
        int perPage = CATEGORY_TOP.equals(category) ? 100 : 250;
        Response<List<CoinMarketResponse>> response = api.getMarkets(
                "usd",
                null,
                "market_cap_desc",
                perPage,
                1,
                true,
                "1h,24h,7d"
        ).execute();
        List<CoinMarketResponse> body = response.body();
        if (body == null) {
            body = Collections.emptyList();
        }
        if (CATEGORY_GAINERS.equals(category)) {
            body.sort((left, right) -> Double.compare(value(right.priceChangePercentage24h), value(left.priceChangePercentage24h)));
        } else if (CATEGORY_LOSERS.equals(category)) {
            body.sort(Comparator.comparingDouble(item -> value(item.priceChangePercentage24h)));
        }
        database.coinDao().upsertAll(mapMarketResponses(body, false));
    }

    private void refreshTrending() throws IOException {
        Response<TrendingResponse> response = api.getTrending().execute();
        TrendingResponse body = response.body();
        List<String> ids = new ArrayList<>();
        if (body != null) {
            for (TrendingResponse.TrendingCoin coin : body.safeCoins()) {
                if (coin != null && coin.item != null && coin.item.id != null) {
                    ids.add(coin.item.id);
                }
            }
        }
        if (ids.isEmpty()) {
            return;
        }
        List<CoinMarketResponse> markets = fetchMarkets(ids, Math.max(20, ids.size()));
        database.coinDao().upsertAll(mapMarketResponses(markets, true));
        database.coinDao().replaceTrending(ids);
    }

    private List<CoinMarketResponse> fetchMarkets(List<String> ids, int perPage) throws IOException {
        String joinedIds = joinIds(ids);
        Response<List<CoinMarketResponse>> response = api.getMarkets(
                "usd",
                joinedIds,
                "market_cap_desc",
                Math.max(1, Math.min(perPage, 250)),
                1,
                true,
                "1h,24h,7d"
        ).execute();
        return response.body() == null ? Collections.emptyList() : response.body();
    }

    private List<CoinEntity> mapMarketResponses(List<CoinMarketResponse> responses, boolean trending) {
        List<CoinEntity> entities = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (CoinMarketResponse response : responses) {
            if (response == null || response.id == null || seen.contains(response.id)) {
                continue;
            }
            seen.add(response.id);
            CoinEntity existing = database.coinDao().getCoin(response.id);
            CoinEntity entity = new CoinEntity(response.id);
            entity.name = response.name;
            entity.symbol = response.symbol == null ? "" : response.symbol.toUpperCase(Locale.US);
            entity.imageUrl = response.image;
            entity.currentPrice = value(response.currentPrice);
            entity.marketCap = value(response.marketCap);
            entity.totalVolume = value(response.totalVolume);
            entity.high24h = value(response.high24h);
            entity.low24h = value(response.low24h);
            entity.priceChangePercentage24h = value(response.priceChangePercentage24h);
            entity.marketCapChangePercentage24h = value(response.marketCapChangePercentage24h);
            entity.circulatingSupply = value(response.circulatingSupply);
            entity.totalSupply = value(response.totalSupply);
            entity.maxSupply = value(response.maxSupply);
            entity.ath = value(response.ath);
            entity.atl = value(response.atl);
            entity.marketCapRank = response.marketCapRank == null ? 0 : response.marketCapRank;
            entity.sparkline = new ArrayList<>(response.sparklinePrices());
            entity.description = existing == null ? "" : existing.description;
            entity.trending = trending || (existing != null && existing.trending);
            entity.lastUpdated = new Date();
            entities.add(entity);
        }
        return entities;
    }

    private CoinEntity mapDetailsResponse(CoinDetailsResponse response, CoinEntity existing) {
        CoinEntity entity = existing == null ? new CoinEntity(response.id) : existing;
        entity.id = response.id;
        entity.name = response.name;
        entity.symbol = response.symbol == null ? "" : response.symbol.toUpperCase(Locale.US);
        entity.imageUrl = response.image == null ? entity.imageUrl : firstNonEmpty(response.image.large, response.image.small, response.image.thumb, entity.imageUrl);
        entity.marketCapRank = response.marketCapRank == null ? entity.marketCapRank : response.marketCapRank;
        entity.description = response.englishDescription();
        if (response.marketData != null) {
            CoinDetailsResponse.MarketData marketData = response.marketData;
            entity.currentPrice = usd(marketData.currentPrice, entity.currentPrice);
            entity.marketCap = usd(marketData.marketCap, entity.marketCap);
            entity.totalVolume = usd(marketData.totalVolume, entity.totalVolume);
            entity.high24h = usd(marketData.high24h, entity.high24h);
            entity.low24h = usd(marketData.low24h, entity.low24h);
            entity.priceChangePercentage24h = value(marketData.priceChangePercentage24h);
            entity.marketCapChangePercentage24h = value(marketData.marketCapChangePercentage24h);
            entity.circulatingSupply = value(marketData.circulatingSupply);
            entity.totalSupply = value(marketData.totalSupply);
            entity.maxSupply = value(marketData.maxSupply);
            entity.ath = usd(marketData.ath, entity.ath);
            entity.atl = usd(marketData.atl, entity.atl);
        }
        entity.lastUpdated = new Date();
        return entity;
    }

    private String joinIds(List<String> ids) {
        StringBuilder builder = new StringBuilder();
        for (String id : ids) {
            if (id == null || id.isEmpty()) {
                continue;
            }
            if (builder.length() > 0) {
                builder.append(',');
            }
            builder.append(id);
        }
        return builder.toString();
    }

    private boolean hasCachedCoins() {
        return !database.coinDao().searchNow("", 0.0, 1.0E15, SORT_RANK, 1).isEmpty();
    }

    private long daysToMillis(String days, int paddingDays) {
        try {
            long parsed = Long.parseLong(days);
            return (parsed + paddingDays) * 24L * 60L * 60L * 1000L;
        } catch (NumberFormatException ignored) {
            return 370L * 24L * 60L * 60L * 1000L;
        }
    }

    private String sanitizeQuery(String query) {
        return query == null ? "" : query.trim();
    }

    private double value(Double value) {
        return value == null || value.isNaN() || value.isInfinite() ? 0.0 : value;
    }

    private double usd(CoinDetailsResponse.CurrencyValues values, double fallback) {
        return values == null || values.usd == null ? fallback : value(values.usd);
    }

    private String firstNonEmpty(String... values) {
        for (String value : values) {
            if (value != null && !value.isEmpty()) {
                return value;
            }
        }
        return "";
    }

    private String friendlyError(Throwable throwable) {
        Throwable cause = throwable instanceof RuntimeException && throwable.getCause() != null
                ? throwable.getCause()
                : throwable;
        if (cause instanceof ApiException) {
            return cause.getMessage();
        }
        if (cause instanceof UnknownHostException) {
            return "No internet connection. Showing cached market data where available.";
        }
        if (cause instanceof SocketTimeoutException) {
            return "The market data request timed out. Pull to refresh again.";
        }
        if (cause instanceof JsonParseException) {
            return "CoinGecko returned data the app could not parse. Cached data is still available.";
        }
        if (cause instanceof IOException) {
            return "Network error while updating prices. Cached data remains available.";
        }
        return "Something went wrong while updating market data.";
    }
}
