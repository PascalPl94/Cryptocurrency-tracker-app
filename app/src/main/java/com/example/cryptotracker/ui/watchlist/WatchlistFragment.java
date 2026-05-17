package com.example.cryptotracker.ui.watchlist;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.data.local.entity.WatchlistEntity;
import com.example.cryptotracker.ui.detail.CoinDetailActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class WatchlistFragment extends Fragment {
    private WatchlistViewModel viewModel;
    private WatchlistAdapter adapter;
    private ChipGroup chipGroup;
    private TextView emptyView;
    private List<WatchlistEntity> watchlists = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_watchlists, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(WatchlistViewModel.class);
        chipGroup = view.findViewById(R.id.watchlist_chips);
        emptyView = view.findViewById(R.id.watchlist_empty);
        RecyclerView recyclerView = view.findViewById(R.id.watchlist_recycler);
        adapter = new WatchlistAdapter(this::openDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(adapter);
        attachTouchHelper(recyclerView);
        bindCreate(view);
        observeData(view);
    }

    private void bindCreate(View view) {
        TextInputEditText input = view.findViewById(R.id.watchlist_name_input);
        MaterialButton create = view.findViewById(R.id.create_watchlist);
        create.setOnClickListener(button -> {
            viewModel.create(input.getText() == null ? "" : input.getText().toString());
            input.setText("");
            InputMethodManager manager = (InputMethodManager) requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (manager != null) {
                manager.hideSoftInputFromWindow(input.getWindowToken(), 0);
            }
        });
    }

    private void observeData(View root) {
        viewModel.watchlists().observe(getViewLifecycleOwner(), next -> {
            watchlists = next == null ? new ArrayList<>() : next;
            renderWatchlistChips();
        });
        viewModel.selectedCoins().observe(getViewLifecycleOwner(), coins -> {
            List<CoinEntity> safeCoins = coins == null ? new ArrayList<>() : coins;
            adapter.submitList(safeCoins);
            emptyView.setVisibility(safeCoins.isEmpty() ? View.VISIBLE : View.GONE);
        });
    }

    private void renderWatchlistChips() {
        chipGroup.setOnCheckedStateChangeListener(null);
        chipGroup.removeAllViews();
        long selected = viewModel.selectedWatchlistId();
        boolean selectedStillExists = false;
        for (WatchlistEntity watchlist : watchlists) {
            Chip chip = new Chip(requireContext());
            chip.setText(watchlist.name);
            chip.setCheckable(true);
            chip.setId(View.generateViewId());
            chip.setTag(watchlist.id);
            chipGroup.addView(chip);
            if (watchlist.id == selected) {
                selectedStillExists = true;
                chip.setChecked(true);
            }
        }
        if (!watchlists.isEmpty() && !selectedStillExists) {
            WatchlistEntity first = watchlists.get(0);
            viewModel.select(first.id);
            for (int i = 0; i < chipGroup.getChildCount(); i++) {
                Chip child = (Chip) chipGroup.getChildAt(i);
                child.setChecked(((Long) child.getTag()) == first.id);
            }
        }
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                return;
            }
            Chip checked = group.findViewById(checkedIds.get(0));
            if (checked != null && checked.getTag() instanceof Long) {
                viewModel.select((Long) checked.getTag());
            }
        });
    }

    private void attachTouchHelper(RecyclerView recyclerView) {
        ItemTouchHelper helper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(ItemTouchHelper.UP | ItemTouchHelper.DOWN, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                adapter.moveItem(viewHolder.getBindingAdapterPosition(), target.getBindingAdapterPosition());
                viewModel.reorder(adapter.currentItems());
                return true;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getBindingAdapterPosition();
                if (position == RecyclerView.NO_POSITION || position >= adapter.currentItems().size()) {
                    return;
                }
                CoinEntity coin = adapter.currentItems().get(position);
                if (direction == ItemTouchHelper.LEFT) {
                    viewModel.removeCoin(coin.id);
                    Snackbar.make(requireView(), getString(R.string.remove) + " " + coin.symbol, Snackbar.LENGTH_LONG)
                            .setAction(R.string.add_watchlist, ignored -> viewModel.addCoin(coin.id))
                            .show();
                } else {
                    viewModel.addToPortfolio(coin.id);
                    adapter.notifyItemChanged(position);
                    Snackbar.make(requireView(), getString(R.string.add_portfolio) + ": " + coin.symbol, Snackbar.LENGTH_SHORT).show();
                }
            }
        });
        helper.attachToRecyclerView(recyclerView);
    }

    private void openDetails(CoinEntity coin) {
        Intent intent = new Intent(requireContext(), CoinDetailActivity.class);
        intent.putExtra(CoinDetailActivity.EXTRA_COIN_ID, coin.id);
        startActivity(intent);
    }
}
