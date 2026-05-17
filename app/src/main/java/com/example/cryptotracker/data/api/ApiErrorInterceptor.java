package com.example.cryptotracker.data.api;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Response;

public class ApiErrorInterceptor implements Interceptor {
    @Override
    public Response intercept(Chain chain) throws IOException {
        Response response = chain.proceed(chain.request());
        if (response.isSuccessful()) {
            return response;
        }
        String message;
        int code = response.code();
        if (code == 429) {
            message = "CoinGecko rate limit reached. Cached prices remain available while the app waits.";
        } else if (code >= 500) {
            message = "CoinGecko is temporarily unavailable. Try again shortly.";
        } else if (code == 404) {
            message = "The requested coin could not be found.";
        } else if (code >= 400) {
            message = "CoinGecko rejected this request. Check the search or filters.";
        } else {
            message = "Unexpected market data response.";
        }
        response.close();
        throw new ApiException(code, message);
    }
}
