package com.interviewprep.patterns.structural.adapter;

public class AdapterExample {
    public static void main(String[] args) {
        PaymentProcessor processor = new LegacyPaymentAdapter(new LegacyPaymentGateway());
        processor.pay(999);
    }
}

interface PaymentProcessor { void pay(int amount); }
class LegacyPaymentGateway { void makePaymentInCents(int cents){ System.out.println("Legacy paid cents=" + cents);} }
class LegacyPaymentAdapter implements PaymentProcessor {
    private final LegacyPaymentGateway legacy;
    LegacyPaymentAdapter(LegacyPaymentGateway legacy) { this.legacy = legacy; }
    public void pay(int amount) { legacy.makePaymentInCents(amount * 100); }
}
