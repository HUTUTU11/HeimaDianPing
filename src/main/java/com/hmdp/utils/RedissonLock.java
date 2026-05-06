package com.hmdp.utils;

import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import java.util.concurrent.TimeUnit;

public class RedissonLock implements ILock {

    private final String name;
    private final RedissonClient redissonClient;
    private RLock lock;

    public RedissonLock(String name, RedissonClient redissonClient) {
        this.name = name;
        this.redissonClient = redissonClient;
    }

    @Override
    public boolean tryLock(long timeoutSec) {
        lock = redissonClient.getLock("lock:" + name);
        try {
            return lock.tryLock(0, timeoutSec, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    @Override
    public void unlock() {
        if (lock != null && lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }
}
