package com.interviewprep.core.concurrency;

public class WaitNotifyExample {
    private static final Object LOCK = new Object();
    private static boolean ready = false;

    public static void main(String[] args) throws InterruptedException {
        Thread consumer = new Thread(() -> {
            synchronized (LOCK) {
                while (!ready) {
                    try {
                        LOCK.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println("Consumer resumed after notifyAll.");
            }
        });

        consumer.start();

        synchronized (LOCK) {
            ready = true;
            LOCK.notifyAll();
        }

        consumer.join();
    }
}
