package com.interviewprep.core.java8;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        Optional<String> maybeEmail = findEmailByUserId("u-101");
        String email = maybeEmail.orElseGet(() -> "not-found@example.com");
        System.out.println(email);
    }

    static Optional<String> findEmailByUserId(String userId) {
        if ("u-101".equals(userId)) {
            return Optional.of("user101@company.com");
        }
        return Optional.empty();
    }
}
