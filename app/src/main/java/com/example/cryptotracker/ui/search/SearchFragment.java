package com.example.cryptotracker.ui.search;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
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

import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.repository.CryptoRepository;
import com.example.cryptotracker.data.repository.OperationState;
import com.example.cryptotracker.ui.detail.CoinDetailActivity;
import com.example.cryptotracker.ui.market.MarketAdapter;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private SearchViewModel viewModel;
    private MarketAdapter adapter;
    private RecyclerView recyclerView;
    private CircularProgressIndicator progress;
    private List<CoinEntity> currentCoins = new ArrayList<>();
    private OperationState currentState = OperationState.idle();
    private boolean gridMode;
    private Runnable pendingRemoteSearch;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);
        recyclerView = view.findViewById(R.id.search_recycler);
        progress = view.findViewById(R.id.search_progress);
        adapter = new MarketAdapter(this::openDetails, () -> viewModel.refreshRemote());
        recyclerView.setAdapter(adapter);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        applyLayoutManager();
        bindSearchInput(view);
        bindPriceSlider(view);
        bindSort(view);
        bindViewMode(view);

        viewModel.results().observe(getViewLifecycleOwner(), coins -> {
            currentCoins = coins == null ? new ArrayList<>() : coins;
            render();
        });
        viewModel.state().observe(getViewLifecycleOwner(), state -> {
            currentState = state == null ? OperationState.idle() : state;
            progress.setVisibility(currentState.getStatus() == OperationState.Status.LOADING ? View.VISIBLE : View.GONE);
            if (currentState.getStatus() == OperationState.Status.ERROR && currentState.getMessage() != null) {
                Snackbar.make(view, currentState.getMessage(), Snackbar.LENGTH_LONG)
                        .setAction(R.string.retry, ignored -> viewModel.refreshRemote())
                        .show();
            }
            render();
        });
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    private void bindSearchInput(View view) {
        TextInputEditText input = view.findViewById(R.id.search_input);
        input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.setQuery(s == null ? "" : s.toString());
                if (pendingRemoteSearch != null) {
                    handler.removeCallbacks(pendingRemoteSearch);
                }
                pendingRemoteSearch = () -> viewModel.refreshRemote();
                handler.postDelayed(pendingRemoteSearch, 450L);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void bindPriceSlider(View view) {
        RangeSlider slider = view.findViewById(R.id.price_slider);
        slider.addOnChangeListener((rangeSlider, value, fromUser) -> {
            List<Float> values = rangeSlider.getValues();
            if (values.size() >= 2) {
                viewModel.setPriceRange(values.get(0), values.get(1));
            }
        });
    }

    private void bindSort(View view) {
        MaterialButtonToggleGroup group = view.findViewById(R.id.sort_group);
        group.addOnButtonCheckedListener((buttonGroup, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            if (checkedId == R.id.sort_price) {
                viewModel.setSort(CryptoRepository.SORT_PRICE_DESC);
            } else if (checkedId == R.id.sort_change) {
                viewModel.setSort(CryptoRepository.SORT_CHANGE_DESC);
            } else {
                viewModel.setSort(CryptoRepository.SORT_RANK);
            }
        });
    }

    private void bindViewMode(View view) {
        MaterialButtonToggleGroup group = view.findViewById(R.id.search_view_mode_group);
        group.addOnButtonCheckedListener((buttonGroup, checkedId, isChecked) -> {
            if (isChecked) {
                gridMode = checkedId == R.id.search_button_grid;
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
        adapter.submitCoins(getString(R.string.search), currentCoins, currentState, getString(R.string.empty_search));
    }

    private void openDetails(CoinEntity coin) {
        Intent intent = new Intent(requireContext(), CoinDetailActivity.class);
        intent.putExtra(CoinDetailActivity.EXTRA_COIN_ID, coin.id);
        startActivity(intent);
    }
}
