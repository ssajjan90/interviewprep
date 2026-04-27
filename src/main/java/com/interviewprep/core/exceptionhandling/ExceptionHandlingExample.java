package com.interviewprep.core.exceptionhandling;

public class ExceptionHandlingExample {
    public static void main(String[] args) {
        try {
            processPayment(-10);
        } catch (InvalidPaymentException ex) {
            System.out.println("Business error: " + ex.getMessage());
        }
    }

    static void processPayment(double amount) {
        if (amount <= 0) {
            throw new InvalidPaymentException("Amount must be positive");
        }
        System.out.println("Payment processed: " + amount);
    }
}

class InvalidPaymentException extends RuntimeException {
    InvalidPaymentException(String message) { super(message); }
}
