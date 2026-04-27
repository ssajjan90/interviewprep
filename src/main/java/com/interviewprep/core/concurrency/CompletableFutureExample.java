package com.interviewprep.core.concurrency;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<String> pipeline = CompletableFuture
                .supplyAsync(() -> "user-profile")
                .thenApply(data -> data + "-validated")
                .thenApply(String::toUpperCase);

        System.out.println(pipeline.join());
    }
}
