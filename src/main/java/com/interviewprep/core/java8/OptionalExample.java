package com.interviewprep.core.java8;

import java.util.Optional;

public class OptionalExample {
    /**
     * Shows safe handling of absent values with Optional.
     * Learning goal: avoid null checks by expressing "value may be missing" explicitly
     * and providing a fallback via {@code orElseGet}.
     */
    public static void main(String[] args) {
        Optional<String> maybeEmail = findEmailByUserId("u-101");
        String email = maybeEmail.orElseGet(() -> "not-found@example.com");
        System.out.println(email);
    }

    /**
     * Simulates a repository/service lookup that may or may not find data.
     * Difference from returning raw String: Optional forces caller to handle the
     * "not found" scenario consciously.
     */
    static Optional<String> findEmailByUserId(String userId) {
        if ("u-101".equals(userId)) {
            return Optional.of("user101@company.com");
        }
        return Optional.empty();
    }
}
