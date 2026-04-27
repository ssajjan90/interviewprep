package com.interviewprep.core.concurrency;

public class MultithreadingBasicsExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            System.out.println("Worker running in: " + Thread.currentThread().getName());
        });

        System.out.println("State before start: " + worker.getState());
        worker.start();
        worker.join();
        System.out.println("State after completion: " + worker.getState());
    }
}
