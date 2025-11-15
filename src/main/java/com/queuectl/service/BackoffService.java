package com.queuectl.service;

public class BackoffService {

    public long calculateDelay(int attempts, int base) {
        return (long) Math.pow(base, attempts);
    }
}
