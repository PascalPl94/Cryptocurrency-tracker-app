package com.example.cryptotracker.data.model;

import java.util.Collections;
import java.util.List;

public class SearchResponse {
    public List<SearchCoin> coins;

    public List<SearchCoin> safeCoins() {
        return coins == null ? Collections.emptyList() : coins;
    }

    public static class SearchCoin {
        public String id;
        public String name;
        public String symbol;
        public String thumb;
        public Integer market_cap_rank;
    }
}
