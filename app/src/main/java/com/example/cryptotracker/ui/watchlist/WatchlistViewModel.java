package com.example.cryptotracker.ui.watchlist;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.example.cryptotracker.CryptoTrackerApp;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;
import com.example.cryptotracker.data.repository.CryptoRepository;

import java.util.Collections;
import java.util.List;

public class WatchlistViewModel extends AndroidViewModel {
    private final CryptoRepository repository;
    private final MutableLiveData<Long> selectedWatchlistId = new MutableLiveData<>(0L);
    private final LiveData<List<CoinEntity>> selectedCoins;

    public WatchlistViewModel(@NonNull Application application) {
        super(application);
        repository = ((CryptoTrackerApp) application).getRepository();
        selectedCoins = Transformations.switchMap(selectedWatchlistId, id -> {
            if (id == null || id <= 0) {
                return new MutableLiveData<List<CoinEntity>>(Collections.emptyList());
            }
            return repository.observeWatchlistCoins(id);
        });
    }

    public LiveData<List<WatchlistEntity>> watchlists() {
        return repository.observeWatchlists();
    }

    public LiveData<List<CoinEntity>> selectedCoins() {
        return selectedCoins;
    }

    public long selectedWatchlistId() {
        Long value = selectedWatchlistId.getValue();
        return value == null ? 0L : value;
    }

    public void select(long watchlistId) {
        selectedWatchlistId.setValue(watchlistId);
    }

    public void create(String name) {
        repository.createWatchlist(name);
    }

    public void removeCoin(String coinId) {
        repository.removeFromWatchlist(selectedWatchlistId(), coinId);
    }

    public void addCoin(String coinId) {
        repository.addToWatchlist(selectedWatchlistId(), coinId);
    }

    public void addToPortfolio(String coinId) {
        repository.addToPortfolio(coinId);
    }

    public void reorder(List<CoinEntity> coins) {
        repository.reorderWatchlistCoins(selectedWatchlistId(), coins);
    }
}
