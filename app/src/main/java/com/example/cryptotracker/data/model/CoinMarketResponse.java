package com.example.cryptotracker.data.model;

import com.google.gson.annotations.SerializedName;

import java.util.Collections;
import java.util.List;

public class CoinMarketResponse {
    public String id;
    public String symbol;
    public String name;
    public String image;
    @SerializedName("current_price")
    public Double currentPrice;
    @SerializedName("market_cap")
    public Double marketCap;
    @SerializedName("market_cap_rank")
    public Integer marketCapRank;
    @SerializedName("total_volume")
    public Double totalVolume;
    @SerializedName("high_24h")
    public Double high24h;
    @SerializedName("low_24h")
    public Double low24h;
    @SerializedName("price_change_percentage_24h")
    public Double priceChangePercentage24h;
    @SerializedName("market_cap_change_percentage_24h")
    public Double marketCapChangePercentage24h;
    @SerializedName("circulating_supply")
    public Double circulatingSupply;
    @SerializedName("total_supply")
    public Double totalSupply;
    @SerializedName("max_supply")
    public Double maxSupply;
    public Double ath;
    public Double atl;
    @SerializedName("sparkline_in_7d")
    public Sparkline sparkline;

    public List<Double> sparklinePrices() {
        return sparkline == null || sparkline.price == null ? Collections.emptyList() : sparkline.price;
    }

    public static class Sparkline {
        public List<Double> price;
    }
}
