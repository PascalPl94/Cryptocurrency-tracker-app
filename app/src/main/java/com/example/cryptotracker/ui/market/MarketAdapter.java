package com.example.cryptotracker.ui.market;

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
import com.example.cryptotracker.data.repository.OperationState;
import com.example.cryptotracker.ui.UiFormat;
import com.example.cryptotracker.ui.view.SparklineView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MarketAdapter extends ListAdapter<MarketListItem, RecyclerView.ViewHolder> {
    public interface CoinClickListener {
        void onCoinClicked(CoinEntity coin);
    }

    public interface RetryClickListener {
        void onRetryClicked();
    }

    private static final Object PRICE_PAYLOAD = new Object();
    private final CoinClickListener coinClickListener;
    private final RetryClickListener retryClickListener;

    public MarketAdapter(CoinClickListener coinClickListener, RetryClickListener retryClickListener) {
        super(DIFF);
        this.coinClickListener = coinClickListener;
        this.retryClickListener = retryClickListener;
        setHasStableIds(true);
    }

    public void submitCoins(String title, List<CoinEntity> coins, OperationState state, String emptyMessage) {
        List<MarketListItem> items = new ArrayList<>();
        items.add(new MarketListItem.Header(title));
        if (coins == null || coins.isEmpty()) {
            boolean loading = state != null && state.getStatus() == OperationState.Status.LOADING;
            boolean error = state != null && state.getStatus() == OperationState.Status.ERROR;
            String message = error && state.getMessage() != null ? state.getMessage() : emptyMessage;
            items.add(new MarketListItem.StateRow(loading, error, message));
        } else {
            for (CoinEntity coin : coins) {
                items.add(new MarketListItem.CoinRow(coin));
            }
        }
        submitList(items);
    }

    public boolean isFullSpan(int position) {
        if (position < 0 || position >= getItemCount()) {
            return true;
        }
        return getItem(position).type() != MarketListItem.TYPE_COIN;
    }

    @Override
    public long getItemId(int position) {
        return getItem(position).stableId().hashCode();
    }

    @Override
    public int getItemViewType(int position) {
        return getItem(position).type();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == MarketListItem.TYPE_HEADER) {
            return new HeaderViewHolder(inflater.inflate(R.layout.item_header, parent, false));
        }
        if (viewType == MarketListItem.TYPE_STATE) {
            return new StateViewHolder(inflater.inflate(R.layout.item_state, parent, false), retryClickListener);
        }
        return new CoinViewHolder(inflater.inflate(R.layout.item_coin_card, parent, false), coinClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MarketListItem item = getItem(position);
        if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind((MarketListItem.Header) item);
        } else if (holder instanceof StateViewHolder) {
            ((StateViewHolder) holder).bind((MarketListItem.StateRow) item);
        } else if (holder instanceof CoinViewHolder) {
            ((CoinViewHolder) holder).bind(((MarketListItem.CoinRow) item).coin);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (!payloads.isEmpty() && holder instanceof CoinViewHolder && getItem(position) instanceof MarketListItem.CoinRow) {
            ((CoinViewHolder) holder).bindPrice(((MarketListItem.CoinRow) getItem(position)).coin);
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }

    @Override
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        View itemView = holder.itemView;
        itemView.setAlpha(0f);
        itemView.setTranslationY(18f);
        itemView.setScaleX(0.98f);
        itemView.setScaleY(0.98f);
        itemView.animate().alpha(1f).translationY(0f).scaleX(1f).scaleY(1f).setDuration(180L).start();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final TextView title;

        HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.header_title);
        }

        void bind(MarketListItem.Header item) {
            title.setText(item.title);
        }
    }

    static class StateViewHolder extends RecyclerView.ViewHolder {
        private final CircularProgressIndicator progress;
        private final TextView message;
        private final MaterialButton action;

        StateViewHolder(@NonNull View itemView, RetryClickListener retryClickListener) {
            super(itemView);
            progress = itemView.findViewById(R.id.state_progress);
            message = itemView.findViewById(R.id.state_message);
            action = itemView.findViewById(R.id.state_action);
            action.setOnClickListener(view -> retryClickListener.onRetryClicked());
        }

        void bind(MarketListItem.StateRow item) {
            progress.setVisibility(item.loading ? View.VISIBLE : View.GONE);
            message.setText(item.message);
            action.setVisibility(item.showAction ? View.VISIBLE : View.GONE);
        }
    }

    static class CoinViewHolder extends RecyclerView.ViewHolder {
        private final ImageView icon;
        private final TextView name;
        private final TextView symbol;
        private final TextView price;
        private final TextView change;
        private final SparklineView sparkline;
        private CoinEntity currentCoin;

        CoinViewHolder(@NonNull View itemView, CoinClickListener listener) {
            super(itemView);
            icon = itemView.findViewById(R.id.coin_icon);
            name = itemView.findViewById(R.id.coin_name);
            symbol = itemView.findViewById(R.id.coin_symbol);
            price = itemView.findViewById(R.id.price);
            change = itemView.findViewById(R.id.change);
            sparkline = itemView.findViewById(R.id.sparkline);
            itemView.setOnClickListener(view -> {
                if (currentCoin != null) {
                    listener.onCoinClicked(currentCoin);
                }
            });
        }

        void bind(CoinEntity coin) {
            currentCoin = coin;
            name.setText(coin.name);
            symbol.setText("#" + coin.marketCapRank + "  " + coin.symbol);
            Glide.with(icon)
                    .load(coin.imageUrl)
                    .placeholder(R.drawable.bg_coin_placeholder)
                    .circleCrop()
                    .into(icon);
            sparkline.setPrices(coin.sparkline);
            bindPrice(coin);
        }

        void bindPrice(CoinEntity coin) {
            price.setText(UiFormat.price(coin.currentPrice));
            change.setText(UiFormat.percent(coin.priceChangePercentage24h));
            int color = itemView.getContext().getColor(coin.priceChangePercentage24h >= 0 ? R.color.gain : R.color.loss);
            change.setTextColor(color);
            sparkline.setChangePercent(coin.priceChangePercentage24h);
        }
    }

    private static final DiffUtil.ItemCallback<MarketListItem> DIFF = new DiffUtil.ItemCallback<MarketListItem>() {
        @Override
        public boolean areItemsTheSame(@NonNull MarketListItem oldItem, @NonNull MarketListItem newItem) {
            return Objects.equals(oldItem.stableId(), newItem.stableId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull MarketListItem oldItem, @NonNull MarketListItem newItem) {
            if (oldItem instanceof MarketListItem.CoinRow && newItem instanceof MarketListItem.CoinRow) {
                CoinEntity oldCoin = ((MarketListItem.CoinRow) oldItem).coin;
                CoinEntity newCoin = ((MarketListItem.CoinRow) newItem).coin;
                return Objects.equals(oldCoin.name, newCoin.name)
                        && oldCoin.currentPrice == newCoin.currentPrice
                        && oldCoin.priceChangePercentage24h == newCoin.priceChangePercentage24h
                        && oldCoin.marketCapRank == newCoin.marketCapRank
                        && Objects.equals(oldCoin.sparkline, newCoin.sparkline);
            }
            return oldItem.stableId().equals(newItem.stableId());
        }

        @Override
        public Object getChangePayload(@NonNull MarketListItem oldItem, @NonNull MarketListItem newItem) {
            if (oldItem instanceof MarketListItem.CoinRow && newItem instanceof MarketListItem.CoinRow) {
                return PRICE_PAYLOAD;
            }
            return null;
        }
    };
}
