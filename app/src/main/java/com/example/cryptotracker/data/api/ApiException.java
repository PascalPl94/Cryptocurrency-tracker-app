package com.example.cryptotracker.data.api;

import java.io.IOException;

public class ApiException extends IOException {
    private final int statusCode;

    public ApiException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
