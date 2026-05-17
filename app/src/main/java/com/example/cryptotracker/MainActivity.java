package com.example.cryptotracker;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.cryptotracker.ui.market.MarketFragment;
import com.example.cryptotracker.ui.search.SearchFragment;
import com.example.cryptotracker.ui.watchlist.WatchlistFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar = findViewById(R.id.toolbar);
        NavigationBarView navigation = findViewById(R.id.bottom_nav);
        navigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_market) {
                show(new MarketFragment(), getString(R.string.market));
                return true;
            }
            if (id == R.id.nav_search) {
                show(new SearchFragment(), getString(R.string.search));
                return true;
            }
            if (id == R.id.nav_watchlist) {
                show(new WatchlistFragment(), getString(R.string.watchlists));
                return true;
            }
            return false;
        });
        if (savedInstanceState == null) {
            navigation.setSelectedItemId(R.id.nav_market);
        }
    }

    private void show(@NonNull Fragment fragment, String title) {
        toolbar.setTitle(title);
        getSupportFragmentManager()
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
