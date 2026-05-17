package com.example.cryptotracker.ui.market;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.example.cryptotracker.CryptoTrackerApp;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.repository.CryptoRepository;
import com.example.cryptotracker.data.repository.OperationState;

import java.util.List;

public class MarketViewModel extends AndroidViewModel {
    private final CryptoRepository repository;
    private final MutableLiveData<String> category = new MutableLiveData<>(CryptoRepository.CATEGORY_TOP);
    private final LiveData<List<CoinEntity>> coins;

    public MarketViewModel(@NonNull Application application) {
        super(application);
        repository = ((CryptoTrackerApp) application).getRepository();
        coins = Transformations.switchMap(category, repository::observeMarket);
    }

    public LiveData<List<CoinEntity>> coins() {
        return coins;
    }

    public LiveData<OperationState> state() {
        return repository.marketState();
    }

    public String category() {
        String value = category.getValue();
        return value == null ? CryptoRepository.CATEGORY_TOP : value;
    }

    public void setCategory(String nextCategory) {
        category.setValue(nextCategory);
        refresh();
    }

    public void refresh() {
        repository.refreshMarket(category());
    }
}
