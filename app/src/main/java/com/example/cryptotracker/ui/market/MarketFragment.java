package com.example.cryptotracker.ui.market;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.repository.CryptoRepository;
import com.example.cryptotracker.data.repository.OperationState;
import com.example.cryptotracker.ui.detail.CoinDetailActivity;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class MarketFragment extends Fragment {
    private MarketViewModel viewModel;
    private MarketAdapter adapter;
    private SwipeRefreshLayout swipeRefreshLayout;
    private CircularProgressIndicator progress;
    private RecyclerView recyclerView;
    private OperationState currentState = OperationState.idle();
    private List<CoinEntity> currentCoins = new ArrayList<>();
    private boolean gridMode;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_market, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(MarketViewModel.class);
        recyclerView = view.findViewById(R.id.recycler);
        swipeRefreshLayout = view.findViewById(R.id.swipe_refresh);
        progress = view.findViewById(R.id.progress);
        adapter = new MarketAdapter(this::openDetails, () -> viewModel.refresh());
        recyclerView.setAdapter(adapter);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        applyLayoutManager();

        swipeRefreshLayout.setOnRefreshListener(() -> viewModel.refresh());
        bindCategories(view);
        bindViewMode(view);

        viewModel.coins().observe(getViewLifecycleOwner(), coins -> {
            currentCoins = coins == null ? new ArrayList<>() : coins;
            render();
        });
        viewModel.state().observe(getViewLifecycleOwner(), state -> {
            currentState = state == null ? OperationState.idle() : state;
            swipeRefreshLayout.setRefreshing(currentState.getStatus() == OperationState.Status.LOADING && !currentCoins.isEmpty());
            progress.setVisibility(currentState.getStatus() == OperationState.Status.LOADING && currentCoins.isEmpty() ? View.VISIBLE : View.GONE);
            if (currentState.getStatus() == OperationState.Status.ERROR && currentState.getMessage() != null) {
                Snackbar.make(view, currentState.getMessage(), Snackbar.LENGTH_LONG)
                        .setAction(R.string.retry, ignored -> viewModel.refresh())
                        .show();
            }
            render();
        });
        viewModel.refresh();
    }

    private void bindCategories(View view) {
        ChipGroup group = view.findViewById(R.id.category_chips);
        group.setOnCheckedStateChangeListener((chipGroup, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                return;
            }
            int id = checkedIds.get(0);
            if (id == R.id.chip_trending) {
                viewModel.setCategory(CryptoRepository.CATEGORY_TRENDING);
            } else if (id == R.id.chip_gainers) {
                viewModel.setCategory(CryptoRepository.CATEGORY_GAINERS);
            } else if (id == R.id.chip_losers) {
                viewModel.setCategory(CryptoRepository.CATEGORY_LOSERS);
            } else {
                viewModel.setCategory(CryptoRepository.CATEGORY_TOP);
            }
        });
    }

    private void bindViewMode(View view) {
        MaterialButtonToggleGroup group = view.findViewById(R.id.view_mode_group);
        group.addOnButtonCheckedListener((buttonGroup, checkedId, isChecked) -> {
            if (isChecked) {
                gridMode = checkedId == R.id.button_grid;
                applyLayoutManager();
            }
        });
    }

    private void applyLayoutManager() {
        if (recyclerView == null || adapter == null) {
            return;
        }
        int baseSpan = getResources().getInteger(R.integer.market_grid_span);
        int span = gridMode ? Math.max(2, baseSpan * 2) : baseSpan;
        GridLayoutManager manager = new GridLayoutManager(requireContext(), span);
        manager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                return adapter.isFullSpan(position) ? span : 1;
            }
        });
        recyclerView.setLayoutManager(manager);
    }

    private void render() {
        if (adapter == null) {
            return;
        }
        adapter.submitCoins(titleForCategory(viewModel.category()), currentCoins, currentState, getString(R.string.empty_market));
    }

    private String titleForCategory(String category) {
        if (CryptoRepository.CATEGORY_TRENDING.equals(category)) {
            return getString(R.string.trending);
        }
        if (CryptoRepository.CATEGORY_GAINERS.equals(category)) {
            return getString(R.string.gainers);
        }
        if (CryptoRepository.CATEGORY_LOSERS.equals(category)) {
            return getString(R.string.losers);
        }
        return getString(R.string.top_100);
    }

    private void openDetails(CoinEntity coin) {
        Intent intent = new Intent(requireContext(), CoinDetailActivity.class);
        intent.putExtra(CoinDetailActivity.EXTRA_COIN_ID, coin.id);
        startActivity(intent);
    }
}
