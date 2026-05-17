package com.example.cryptotracker.data.api;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class CacheControlInterceptor implements Interceptor {
    private static final int ONLINE_CACHE_SECONDS = 60;
    private static final int OFFLINE_CACHE_DAYS = 7;
    private final NetworkMonitor networkMonitor;

    public CacheControlInterceptor(NetworkMonitor networkMonitor) {
        this.networkMonitor = networkMonitor;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        if (!networkMonitor.isOnline()) {
            CacheControl cacheControl = new CacheControl.Builder()
                    .onlyIfCached()
                    .maxStale(OFFLINE_CACHE_DAYS, TimeUnit.DAYS)
                    .build();
            request = request.newBuilder().cacheControl(cacheControl).build();
        }

        Response response = chain.proceed(request);
        if (networkMonitor.isOnline()) {
            return response.newBuilder()
                    .header("Cache-Control", "public, max-age=" + ONLINE_CACHE_SECONDS)
                    .build();
        }
        return response;
    }
}
