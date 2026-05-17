package com.example.cryptotracker.data.repository;

public class OperationState {
    public enum Status {
        IDLE,
        LOADING,
        SUCCESS,
        ERROR
    }

    private final Status status;
    private final String message;
    private final boolean usingCache;

    private OperationState(Status status, String message, boolean usingCache) {
        this.status = status;
        this.message = message;
        this.usingCache = usingCache;
    }

    public static OperationState idle() {
        return new OperationState(Status.IDLE, null, false);
    }

    public static OperationState loading() {
        return new OperationState(Status.LOADING, null, false);
    }

    public static OperationState success(boolean usingCache) {
        return new OperationState(Status.SUCCESS, null, usingCache);
    }

    public static OperationState error(String message, boolean usingCache) {
        return new OperationState(Status.ERROR, message, usingCache);
    }

    public Status getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public boolean isUsingCache() {
        return usingCache;
    }
}
