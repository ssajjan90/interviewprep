package com.interviewprep.core.jvm;

public class JvmMemoryExample {
    private static final String STATIC_DATA = "Stored in method area/metaspace metadata context";

    public static void main(String[] args) {
        int stackValue = 42; // Stored in stack frame
        User user = new User("Alice"); // Object allocated on heap
        System.out.println(STATIC_DATA);
        System.out.println("Stack value: " + stackValue + ", Heap value: " + user.name);
    }

    static class User {
        final String name;
        User(String name) { this.name = name; }
    }
}
