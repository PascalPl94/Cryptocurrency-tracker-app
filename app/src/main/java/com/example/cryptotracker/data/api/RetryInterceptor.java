package com.example.cryptotracker.data.api;

import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

import okhttp3.Interceptor;
import okhttp3.Response;

public class RetryInterceptor implements Interceptor {
    private static final int MAX_RETRIES = 3;
    private static final long BASE_DELAY_MS = 600L;

    @Override
    public Response intercept(Chain chain) throws IOException {
        IOException lastException = null;
        Response response = null;

        for (int attempt = 0; attempt <= MAX_RETRIES; attempt++) {
            if (response != null) {
                response.close();
            }
            try {
                response = chain.proceed(chain.request());
                if (!shouldRetry(response.code()) || attempt == MAX_RETRIES) {
                    return response;
                }
                sleepForAttempt(response, attempt);
            } catch (IOException exception) {
                lastException = exception;
                if (attempt == MAX_RETRIES) {
                    throw exception;
                }
                sleepForAttempt(null, attempt);
            }
        }

        if (lastException != null) {
            throw lastException;
        }
        return response;
    }

    private boolean shouldRetry(int code) {
        return code == 429 || code == 408 || code >= 500;
    }

    private void sleepForAttempt(Response response, int attempt) throws IOException {
        long retryAfterMs = retryAfterMillis(response);
        long backoff = BASE_DELAY_MS * (1L << attempt);
        long jitter = ThreadLocalRandom.current().nextLong(100L, 350L);
        long delay = retryAfterMs > 0 ? retryAfterMs : backoff + jitter;
        try {
            Thread.sleep(delay);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IOException(String.format(Locale.US, "Retry interrupted after attempt %d.", attempt + 1), exception);
        }
    }

    private long retryAfterMillis(Response response) {
        if (response == null) {
            return 0L;
        }
        String retryAfter = response.header("Retry-After");
        if (retryAfter == null) {
            return 0L;
        }
        try {
            return Math.max(0L, Long.parseLong(retryAfter.trim()) * 1000L);
        } catch (NumberFormatException ignored) {
            return 0L;
        }
    }
}
