package com.example.cryptotracker.data.api;

import com.example.cryptotracker.data.model.CoinDetailsResponse;
import com.example.cryptotracker.data.model.CoinMarketResponse;
import com.example.cryptotracker.data.model.MarketChartResponse;
import com.example.cryptotracker.data.model.SearchResponse;
import com.example.cryptotracker.data.model.TrendingResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface CoinGeckoApi {
    @GET("coins/markets")
    Call<List<CoinMarketResponse>> getMarkets(
            @Query("vs_currency") String currency,
            @Query("ids") String ids,
            @Query("order") String order,
            @Query("per_page") int perPage,
            @Query("page") int page,
            @Query("sparkline") boolean sparkline,
            @Query("price_change_percentage") String priceChangePercentage
    );

    @GET("search/trending")
    Call<TrendingResponse> getTrending();

    @GET("search")
    Call<SearchResponse> searchCoins(@Query("query") String query);

    @GET("coins/{id}")
    Call<CoinDetailsResponse> getCoinDetails(
            @Path("id") String id,
            @Query("localization") boolean localization,
            @Query("tickers") boolean tickers,
            @Query("market_data") boolean marketData,
            @Query("community_data") boolean communityData,
            @Query("developer_data") boolean developerData,
            @Query("sparkline") boolean sparkline
    );

    @GET("coins/{id}/market_chart")
    Call<MarketChartResponse> getMarketChart(
            @Path("id") String id,
            @Query("vs_currency") String currency,
            @Query("days") String days
    );
}
