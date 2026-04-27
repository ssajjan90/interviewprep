package com.interviewprep.core.java8;

import java.util.List;

public class StreamsExample {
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

    record Order(String id, int amount) {}
}
