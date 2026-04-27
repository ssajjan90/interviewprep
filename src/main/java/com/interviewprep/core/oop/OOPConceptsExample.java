package com.interviewprep.core.oop;

/** Demonstrates OOP pillars and SOLID-friendly design. */
public class OOPConceptsExample {
    public static void main(String[] args) {
        Vehicle car = new Car("Sedan"); // Abstraction + polymorphism
        car.start();

        PaymentService paymentService = new PaymentService(new CardPayment());
        paymentService.pay(1200.00);
    }
}

abstract class Vehicle {
    protected final String name;
    protected Vehicle(String name) { this.name = name; }
    abstract void start();
}

class Car extends Vehicle {
    Car(String name) { super(name); }
    @Override
    void start() { System.out.println(name + " starts with keyless ignition."); }
}

interface PaymentMethod { void pay(double amount); }

class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) { System.out.println("Paid using card: " + amount); }
}

class PaymentService {
    private final PaymentMethod paymentMethod; // Dependency inversion
    PaymentService(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    void pay(double amount) { paymentMethod.pay(amount); }
}
