package com.example.cryptotracker.ui.market;

import com.example.cryptotracker.data.local.entity.CoinEntity;

public abstract class MarketListItem {
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_COIN = 2;
    public static final int TYPE_STATE = 3;

    abstract int type();

    abstract String stableId();

    public static class Header extends MarketListItem {
        public final String title;

        public Header(String title) {
            this.title = title;
        }

        @Override
        int type() {
            return TYPE_HEADER;
        }

        @Override
        String stableId() {
            return "header:" + title;
        }
    }

    public static class CoinRow extends MarketListItem {
        public final CoinEntity coin;

        public CoinRow(CoinEntity coin) {
            this.coin = coin;
        }

        @Override
        int type() {
            return TYPE_COIN;
        }

        @Override
        String stableId() {
            return "coin:" + coin.id;
        }
    }

    public static class StateRow extends MarketListItem {
        public final boolean loading;
        public final boolean showAction;
        public final String message;

        public StateRow(boolean loading, boolean showAction, String message) {
            this.loading = loading;
            this.showAction = showAction;
            this.message = message;
        }

        @Override
        int type() {
            return TYPE_STATE;
        }

        @Override
        String stableId() {
            return "state:" + loading + ":" + showAction + ":" + message;
        }
    }
}
