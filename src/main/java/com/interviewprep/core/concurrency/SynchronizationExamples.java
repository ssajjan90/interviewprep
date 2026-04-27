package com.interviewprep.core.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public class SynchronizationExamples {
    private volatile boolean running = true; // Visibility across threads
    private int counter;
    private final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        SynchronizationExamples ex = new SynchronizationExamples();
        ex.incrementWithSynchronized();
        ex.incrementWithLock();
        ex.stop();
        System.out.println("Counter=" + ex.counter + ", running=" + ex.running);
    }

    synchronized void incrementWithSynchronized() {
        counter++;
    }

    void incrementWithLock() {
        lock.lock();
        try {
            counter++;
        } finally {
            lock.unlock();
        }
    }

    void stop() {
        running = false;
    }
}
