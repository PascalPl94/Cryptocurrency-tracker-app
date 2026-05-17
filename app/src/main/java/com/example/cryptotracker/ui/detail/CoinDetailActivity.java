package com.example.cryptotracker.ui.detail;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.cryptotracker.CryptoTrackerApp;
import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.repository.CryptoRepository;
import com.example.cryptotracker.data.repository.OperationState;
import com.example.cryptotracker.ui.UiFormat;
import com.example.cryptotracker.ui.view.SparklineView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.snackbar.Snackbar;

public class CoinDetailActivity extends AppCompatActivity {
    public static final String EXTRA_COIN_ID = "coin_id";
    private static final String HISTORY_RANGE = "7";

    private CryptoRepository repository;
    private String coinId;
    private CollapsingToolbarLayout collapsingToolbar;
    private ImageView icon;
    private TextView symbol;
    private TextView price;
    private TextView change;
    private SparklineView chart;
    private TextView marketCap;
    private TextView volume;
    private TextView supply;
    private TextView ath;
    private TextView atl;
    private TextView range;
    private TextView description;
    private CircularProgressIndicator progress;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coin_detail);
        coinId = getIntent().getStringExtra(EXTRA_COIN_ID);
        if (coinId == null || coinId.isEmpty()) {
            finish();
            return;
        }
        repository = ((CryptoTrackerApp) getApplication()).getRepository();
        bindViews();
        bindActions();
        observe();
        repository.refreshCoinDetails(coinId);
    }

    private void bindViews() {
        collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        MaterialToolbar toolbar = findViewById(R.id.detail_toolbar);
        toolbar.setNavigationOnClickListener(view -> finish());
        icon = findViewById(R.id.detail_icon);
        symbol = findViewById(R.id.detail_symbol);
        price = findViewById(R.id.detail_price);
        change = findViewById(R.id.detail_change);
        chart = findViewById(R.id.detail_chart);
        marketCap = findViewById(R.id.stat_market_cap);
        volume = findViewById(R.id.stat_volume);
        supply = findViewById(R.id.stat_supply);
        ath = findViewById(R.id.stat_ath);
        atl = findViewById(R.id.stat_atl);
        range = findViewById(R.id.stat_range);
        description = findViewById(R.id.detail_description);
        progress = findViewById(R.id.detail_progress);
    }

    private void bindActions() {
        ExtendedFloatingActionButton watchlistFab = findViewById(R.id.detail_watchlist_fab);
        MaterialButton portfolio = findViewById(R.id.detail_portfolio);
        watchlistFab.setOnClickListener(view -> {
            repository.addToDefaultWatchlist(coinId);
            Snackbar.make(view, R.string.add_watchlist, Snackbar.LENGTH_SHORT).show();
        });
        portfolio.setOnClickListener(view -> {
            repository.addToPortfolio(coinId);
            Snackbar.make(view, R.string.add_portfolio, Snackbar.LENGTH_SHORT).show();
        });
    }

    private void observe() {
        repository.observeCoin(coinId).observe(this, this::renderCoin);
        repository.observePriceHistory(coinId, HISTORY_RANGE).observe(this, points -> chart.setPricePoints(points));
        repository.detailState().observe(this, state -> {
            OperationState safeState = state == null ? OperationState.idle() : state;
            progress.setVisibility(safeState.getStatus() == OperationState.Status.LOADING ? View.VISIBLE : View.GONE);
            if (safeState.getStatus() == OperationState.Status.ERROR && safeState.getMessage() != null) {
                Snackbar.make(progress, safeState.getMessage(), Snackbar.LENGTH_LONG)
                        .setAction(R.string.retry, ignored -> repository.refreshCoinDetails(coinId))
                        .show();
            }
        });
    }

    private void renderCoin(CoinEntity coin) {
        if (coin == null) {
            return;
        }
        collapsingToolbar.setTitle(coin.name);
        symbol.setText(coin.symbol);
        price.setText(UiFormat.price(coin.currentPrice));
        change.setText(UiFormat.percent(coin.priceChangePercentage24h));
        change.setTextColor(getColor(coin.priceChangePercentage24h >= 0 ? R.color.gain : R.color.loss));
        chart.setPrices(coin.sparkline);
        chart.setChangePercent(coin.priceChangePercentage24h);
        Glide.with(icon)
                .load(coin.imageUrl)
                .placeholder(R.drawable.bg_coin_placeholder)
                .circleCrop()
                .into(icon);
        marketCap.setText(UiFormat.stat("Market cap", UiFormat.compactCurrency(coin.marketCap)));
        volume.setText(UiFormat.stat("24h volume", UiFormat.compactCurrency(coin.totalVolume)));
        supply.setText(UiFormat.stat("Supply", UiFormat.compact(coin.circulatingSupply)));
        ath.setText(UiFormat.stat("All-time high", UiFormat.price(coin.ath)));
        atl.setText(UiFormat.stat("All-time low", UiFormat.price(coin.atl)));
        range.setText(UiFormat.stat("24h range", UiFormat.price(coin.low24h) + " - " + UiFormat.price(coin.high24h)));
        description.setText(TextUtils.isEmpty(coin.description) ? getString(R.string.offline_ready) : coin.description);
    }
}
