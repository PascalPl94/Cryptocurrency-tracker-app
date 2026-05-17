package com.example.cryptotracker.data.model;

import java.util.Collections;
import java.util.List;

public class MarketChartResponse {
    public List<List<Double>> prices;

    public List<List<Double>> safePrices() {
        return prices == null ? Collections.emptyList() : prices;
    }
}
