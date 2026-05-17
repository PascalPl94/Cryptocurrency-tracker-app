package com.example.cryptotracker.ui.search;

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

public class SearchViewModel extends AndroidViewModel {
    private final CryptoRepository repository;
    private final MutableLiveData<SearchParams> params = new MutableLiveData<>(new SearchParams("", 0.0, 100000.0, CryptoRepository.SORT_RANK));
    private final LiveData<List<CoinEntity>> results;

    public SearchViewModel(@NonNull Application application) {
        super(application);
        repository = ((CryptoTrackerApp) application).getRepository();
        results = Transformations.switchMap(params, next -> repository.searchCoins(next.query, next.minPrice, next.maxPrice, next.sort));
    }

    public LiveData<List<CoinEntity>> results() {
        return results;
    }

    public LiveData<OperationState> state() {
        return repository.searchState();
    }

    public SearchParams params() {
        SearchParams value = params.getValue();
        return value == null ? new SearchParams("", 0.0, 100000.0, CryptoRepository.SORT_RANK) : value;
    }

    public void setQuery(String query) {
        SearchParams old = params();
        params.setValue(new SearchParams(query, old.minPrice, old.maxPrice, old.sort));
    }

    public void setPriceRange(double minPrice, double maxPrice) {
        SearchParams old = params();
        params.setValue(new SearchParams(old.query, minPrice, maxPrice, old.sort));
    }

    public void setSort(String sort) {
        SearchParams old = params();
        params.setValue(new SearchParams(old.query, old.minPrice, old.maxPrice, sort));
    }

    public void refreshRemote() {
        repository.refreshSearch(params().query);
    }

    public static class SearchParams {
        final String query;
        final double minPrice;
        final double maxPrice;
        final String sort;

        SearchParams(String query, double minPrice, double maxPrice, String sort) {
            this.query = query == null ? "" : query;
            this.minPrice = minPrice;
            this.maxPrice = maxPrice;
            this.sort = sort;
        }
    }
}
