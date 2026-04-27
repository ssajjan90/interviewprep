package com.interviewprep.core.equalshashcode;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EqualsHashCodeExample {
    public static void main(String[] args) {
        Set<UserKey> keys = new HashSet<>();
        keys.add(new UserKey("user-1", "tenant-a"));
        keys.add(new UserKey("user-1", "tenant-a"));
        System.out.println("Set size should be 1: " + keys.size());
    }
}

class UserKey {
    private final String userId;
    private final String tenantId;

    UserKey(String userId, String tenantId) {
        this.userId = userId;
        this.tenantId = tenantId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserKey userKey)) return false;
        return Objects.equals(userId, userKey.userId) && Objects.equals(tenantId, userKey.tenantId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, tenantId);
    }
}
