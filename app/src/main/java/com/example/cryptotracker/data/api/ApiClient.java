package com.example.cryptotracker.data.api;

import android.content.Context;

import java.io.File;
import java.util.concurrent.TimeUnit;

import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static final String BASE_URL = "https://api.coingecko.com/api/v3/";
    private static final long CACHE_SIZE = 25L * 1024L * 1024L;

    private ApiClient() {
    }

    public static CoinGeckoApi create(Context context) {
        NetworkMonitor networkMonitor = new NetworkMonitor(context);
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);

        OkHttpClient client = new OkHttpClient.Builder()
                .cache(new Cache(new File(context.getCacheDir(), "coingecko_http"), CACHE_SIZE))
                .connectTimeout(12, TimeUnit.SECONDS)
                .readTimeout(18, TimeUnit.SECONDS)
                .writeTimeout(18, TimeUnit.SECONDS)
                .addInterceptor(new RateLimitInterceptor())
                .addInterceptor(new CacheControlInterceptor(networkMonitor))
                .addInterceptor(new ApiErrorInterceptor())
                .addInterceptor(new RetryInterceptor())
                .addInterceptor(loggingInterceptor)
                .build();

        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CoinGeckoApi.class);
    }
}
