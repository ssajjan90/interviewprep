package com.interviewprep.core.java8;

import java.util.List;

public class Java8FeaturesExample {
    /**
     * Demonstrates the most asked Java 8 building blocks in one flow:
     * <ul>
     *     <li>Lambda expression for behavior implementation</li>
     *     <li>Method reference for cleaner function passing</li>
     *     <li>Default and static interface methods for API evolution</li>
     * </ul>
     * Learning goal: understand that all three features reduce boilerplate but solve
     * different needs (implementation, invocation style, interface extensibility).
     */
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
    /**
     * Represents a generic math action on two numbers.
     * Learning goal: focus on "what to do" (operation) instead of creating full classes.
     */
    int apply(int a, int b);
}

interface GreetingService {
    /**
     * Default method adds behavior without forcing existing implementations to change.
     * Difference from static method: default methods are invoked on object instances.
     */
    default void sayHello(String name) { System.out.println("Hello " + name); }

    /**
     * Static utility-like behavior tied to the interface type itself.
     * Difference from default method: static methods cannot be overridden by implementations.
     */
    static void sayGoodbye(String name) { System.out.println("Goodbye " + name); }
}

class GreetingServiceImpl implements GreetingService {}
