package com.example.cryptotracker.ui.watchlist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.cryptotracker.R;
import com.example.cryptotracker.data.local.entity.CoinEntity;
import com.example.cryptotracker.ui.UiFormat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class WatchlistAdapter extends ListAdapter<CoinEntity, WatchlistAdapter.ViewHolder> {
    public interface CoinClickListener {
        void onCoinClicked(CoinEntity coin);
    }

    private final CoinClickListener listener;

    public WatchlistAdapter(CoinClickListener listener) {
        super(DIFF);
        this.listener = listener;
        setHasStableIds(true);
    }

    @Override
    public long getItemId(int position) {
        return getItem(position).id.hashCode();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_watchlist_coin, parent, false);
        return new ViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public void moveItem(int from, int to) {
        if (from < 0 || to < 0 || from >= getItemCount() || to >= getItemCount()) {
            return;
        }
        List<CoinEntity> mutable = new ArrayList<>(getCurrentList());
        Collections.swap(mutable, from, to);
        submitList(mutable);
    }

    public List<CoinEntity> currentItems() {
        return new ArrayList<>(getCurrentList());
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView icon;
        private final TextView name;
        private final TextView symbol;
        private final TextView price;
        private final TextView change;
        private CoinEntity currentCoin;

        ViewHolder(@NonNull View itemView, CoinClickListener listener) {
            super(itemView);
            icon = itemView.findViewById(R.id.watch_coin_icon);
            name = itemView.findViewById(R.id.watch_coin_name);
            symbol = itemView.findViewById(R.id.watch_coin_symbol);
            price = itemView.findViewById(R.id.watch_coin_price);
            change = itemView.findViewById(R.id.watch_coin_change);
            itemView.setOnClickListener(view -> {
                if (currentCoin != null) {
                    listener.onCoinClicked(currentCoin);
                }
            });
        }

        void bind(CoinEntity coin) {
            currentCoin = coin;
            name.setText(coin.name);
            symbol.setText(coin.symbol);
            price.setText(UiFormat.price(coin.currentPrice));
            change.setText(UiFormat.percent(coin.priceChangePercentage24h));
            change.setTextColor(itemView.getContext().getColor(coin.priceChangePercentage24h >= 0 ? R.color.gain : R.color.loss));
            Glide.with(icon)
                    .load(coin.imageUrl)
                    .placeholder(R.drawable.bg_coin_placeholder)
                    .circleCrop()
                    .into(icon);
        }
    }

    private static final DiffUtil.ItemCallback<CoinEntity> DIFF = new DiffUtil.ItemCallback<CoinEntity>() {
        @Override
        public boolean areItemsTheSame(@NonNull CoinEntity oldItem, @NonNull CoinEntity newItem) {
            return Objects.equals(oldItem.id, newItem.id);
        }

        @Override
        public boolean areContentsTheSame(@NonNull CoinEntity oldItem, @NonNull CoinEntity newItem) {
            return Objects.equals(oldItem.name, newItem.name)
                    && oldItem.currentPrice == newItem.currentPrice
                    && oldItem.priceChangePercentage24h == newItem.priceChangePercentage24h
                    && Objects.equals(oldItem.imageUrl, newItem.imageUrl);
        }
    };
}
