package com.interviewprep.core.java8;

import java.util.List;

public class StreamsExample {
    /**
     * Demonstrates a typical stream pipeline:
     * filter -> map -> reduce.
     * Learning goal: understand how same dataset goes through different operations where
     * each step has a separate responsibility (selection, transformation, aggregation).
     */
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("o1", 500),
                new Order("o2", 1800),
                new Order("o3", 2200)
        );

        int highValueTotal = orders.stream()
                .filter(o -> o.amount() >= 1000)
                .map(Order::amount)
                .reduce(0, Integer::sum);

        System.out.println("High value total = " + highValueTotal);
    }

    /**
     * Immutable data carrier for stream processing examples.
     * Learning goal: keep input objects simple so stream operations stay focused.
     */
    record Order(String id, int amount) {}
}
