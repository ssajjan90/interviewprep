package com.interviewprep.core.concurrency;

import java.util.List;
import java.util.concurrent.*;

public class ExecutorServiceExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<String>> jobs = List.of(
                () -> "Job-1 done",
                () -> "Job-2 done",
                () -> "Job-3 done"
        );

        for (Future<String> future : executor.invokeAll(jobs)) {
            System.out.println(future.get());
        }

        executor.shutdown();
    }
}
