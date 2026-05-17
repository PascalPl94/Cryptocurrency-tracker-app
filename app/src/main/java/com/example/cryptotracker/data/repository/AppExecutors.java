package com.example.cryptotracker.data.repository;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class AppExecutors {
    private static final int IO_THREADS = 4;
    private final ExecutorService diskIo = Executors.newSingleThreadExecutor();
    private final ExecutorService networkIo = Executors.newFixedThreadPool(IO_THREADS);

    public ExecutorService diskIo() {
        return diskIo;
    }

    public ExecutorService networkIo() {
        return networkIo;
    }
}
