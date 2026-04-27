package com.interviewprep.core.generics;

import java.util.List;

public class GenericsExample {
    public static void main(String[] args) {
        Box<String> messageBox = new Box<>();
        messageBox.set("Interview Ready");
        System.out.println(messageBox.get());

        printNumbers(List.of(1, 2, 3));
    }

    static void printNumbers(List<? extends Number> numbers) {
        numbers.forEach(System.out::println);
    }
}

class Box<T> {
    private T value;
    public T get() { return value; }
    public void set(T value) { this.value = value; }
}
