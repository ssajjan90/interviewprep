package com.interviewprep.core.java8;

import java.util.List;

public class Java8FeaturesExample {
    public static void main(String[] args) {
        // Lambda + functional interface
        MathOperation add = (a, b) -> a + b;
        System.out.println("Add: " + add.apply(2, 3));

        // Method reference
        List<String> names = List.of("java", "backend", "interview");
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        // Default method in interface
        GreetingService greetingService = new GreetingServiceImpl();
        greetingService.sayHello("Engineer");
        GreetingService.sayGoodbye("Engineer"); // Static method
    }
}

@FunctionalInterface
interface MathOperation {
    int apply(int a, int b);
}

interface GreetingService {
    default void sayHello(String name) { System.out.println("Hello " + name); }
    static void sayGoodbye(String name) { System.out.println("Goodbye " + name); }
}

class GreetingServiceImpl implements GreetingService {}
