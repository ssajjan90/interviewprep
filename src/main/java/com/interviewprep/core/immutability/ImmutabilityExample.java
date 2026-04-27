package com.interviewprep.core.immutability;

import java.util.ArrayList;
import java.util.List;

public class ImmutabilityExample {
    public static void main(String[] args) {
        ImmutableUser user = new ImmutableUser("u1", List.of("USER", "REVIEWER"));
        System.out.println(user);
    }
}

final class ImmutableUser {
    private final String id;
    private final List<String> roles;

    ImmutableUser(String id, List<String> roles) {
        this.id = id;
        this.roles = new ArrayList<>(roles); // Defensive copy
    }

    public String getId() { return id; }

    public List<String> getRoles() {
        return List.copyOf(roles); // Return immutable copy
    }

    @Override
    public String toString() {
        return "ImmutableUser{id='" + id + "', roles=" + roles + "}";
    }
}
