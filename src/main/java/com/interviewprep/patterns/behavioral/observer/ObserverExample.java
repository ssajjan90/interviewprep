package com.interviewprep.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverExample {
    public static void main(String[] args) {
        OrderPublisher publisher = new OrderPublisher();
        publisher.subscribe(status -> System.out.println("Email -> " + status));
        publisher.subscribe(status -> System.out.println("SMS -> " + status));
        publisher.updateStatus("ORDER_SHIPPED");
    }
}

interface OrderListener { void onStatusChange(String status); }
class OrderPublisher {
    private final List<OrderListener> listeners = new ArrayList<>();
    void subscribe(OrderListener listener){ listeners.add(listener); }
    void updateStatus(String status){ listeners.forEach(l -> l.onStatusChange(status)); }
}
