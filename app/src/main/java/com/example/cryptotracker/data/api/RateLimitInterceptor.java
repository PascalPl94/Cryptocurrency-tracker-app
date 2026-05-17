package com.example.cryptotracker.data.api;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Response;

public class RateLimitInterceptor implements Interceptor {
    private static final long MIN_INTERVAL_MS = 1300L;
    private long lastRequestAt = 0L;

    @Override
    public Response intercept(Chain chain) throws IOException {
        synchronized (this) {
            long now = System.currentTimeMillis();
            long wait = MIN_INTERVAL_MS - (now - lastRequestAt);
            if (wait > 0) {
                try {
                    Thread.sleep(wait);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Request interrupted while respecting CoinGecko rate limits.", exception);
                }
            }
            lastRequestAt = System.currentTimeMillis();
        }
        return chain.proceed(chain.request());
    }
}
