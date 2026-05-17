package com.example.cryptotracker.ui;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public final class UiFormat {
    private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance(Locale.US);
    private static final DecimalFormat SMALL_PRICE = new DecimalFormat("$0.000000");
    private static final DecimalFormat PERCENT = new DecimalFormat("+0.00%;-0.00%");
    private static final DecimalFormat COMPACT = new DecimalFormat("0.##");

    static {
        CURRENCY.setMaximumFractionDigits(2);
        CURRENCY.setMinimumFractionDigits(2);
    }

    private UiFormat() {
    }

    public static String price(double value) {
        if (value > 0 && value < 1) {
            return SMALL_PRICE.format(value);
        }
        return CURRENCY.format(value);
    }

    public static String compactCurrency(double value) {
        return "$" + compact(value);
    }

    public static String compact(double value) {
        double abs = Math.abs(value);
        if (abs >= 1_000_000_000_000.0) {
            return COMPACT.format(value / 1_000_000_000_000.0) + "T";
        }
        if (abs >= 1_000_000_000.0) {
            return COMPACT.format(value / 1_000_000_000.0) + "B";
        }
        if (abs >= 1_000_000.0) {
            return COMPACT.format(value / 1_000_000.0) + "M";
        }
        if (abs >= 1_000.0) {
            return COMPACT.format(value / 1_000.0) + "K";
        }
        return COMPACT.format(value);
    }

    public static String percent(double value) {
        return PERCENT.format(value / 100.0);
    }

    public static String stat(String label, String value) {
        return label + "\n" + value;
    }
}
