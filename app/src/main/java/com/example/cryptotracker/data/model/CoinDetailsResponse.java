package com.example.cryptotracker.data.model;

import com.google.gson.annotations.SerializedName;

public class CoinDetailsResponse {
    public String id;
    public String symbol;
    public String name;
    public Image image;
    public Description description;
    @SerializedName("market_cap_rank")
    public Integer marketCapRank;
    @SerializedName("market_data")
    public MarketData marketData;

    public String englishDescription() {
        return description == null || description.en == null ? "" : description.en.replaceAll("<[^>]*>", "");
    }

    public static class Image {
        public String thumb;
        public String small;
        public String large;
    }

    public static class Description {
        public String en;
    }

    public static class MarketData {
        @SerializedName("current_price")
        public CurrencyValues currentPrice;
        @SerializedName("market_cap")
        public CurrencyValues marketCap;
        @SerializedName("total_volume")
        public CurrencyValues totalVolume;
        @SerializedName("high_24h")
        public CurrencyValues high24h;
        @SerializedName("low_24h")
        public CurrencyValues low24h;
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
        public CurrencyValues ath;
        public CurrencyValues atl;
    }

    public static class CurrencyValues {
        public Double usd;
    }
}
