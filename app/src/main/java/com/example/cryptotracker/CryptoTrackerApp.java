package com.example.cryptotracker;

import android.app.Application;

import com.example.cryptotracker.data.repository.CryptoRepository;
import com.google.android.material.color.DynamicColors;

public class CryptoTrackerApp extends Application {
    private CryptoRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
        repository = CryptoRepository.getInstance(this);
    }

    public CryptoRepository getRepository() {
        return repository;
    }
}
