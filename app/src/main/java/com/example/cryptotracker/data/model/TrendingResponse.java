package com.example.cryptotracker.data.model;

import java.util.Collections;
import java.util.List;

public class TrendingResponse {
    public List<TrendingCoin> coins;

    public List<TrendingCoin> safeCoins() {
        return coins == null ? Collections.emptyList() : coins;
    }

    public static class TrendingCoin {
        public TrendingItem item;
    }

    public static class TrendingItem {
        public String id;
        public String name;
        public String symbol;
        public String thumb;
        public String small;
        public Integer market_cap_rank;
    }
}
