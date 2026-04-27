package com.interviewprep.core.concurrency;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadlockPreventionExample {
    private final Lock lockA = new ReentrantLock();
    private final Lock lockB = new ReentrantLock();

    public static void main(String[] args) {
        DeadlockPreventionExample ex = new DeadlockPreventionExample();
        ex.safeTransfer();
    }

    void safeTransfer() {
        // Consistent lock ordering avoids deadlock.
        lockA.lock();
        try {
            lockB.lock();
            try {
                System.out.println("Critical section without deadlock.");
            } finally {
                lockB.unlock();
            }
        } finally {
            lockA.unlock();
        }
    }
}
