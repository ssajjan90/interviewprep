package com.interviewprep.core.concurrency;

import java.util.concurrent.*;

public class RunnableVsCallableExample {
    /**
     * Compares submitting Runnable and Callable to the same ExecutorService.
     * Learning goal: both represent asynchronous work, but Callable is preferred when
     * you need a computed result (or checked exception propagation) through Future.
     */
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);

        Runnable runnableTask = () -> System.out.println("Runnable has no return value.");
        Callable<Integer> callableTask = () -> 42;

        pool.submit(runnableTask);
        Future<Integer> result = pool.submit(callableTask);
        System.out.println("Callable result: " + result.get());

        pool.shutdown();
    }
}
