package com.interviewprep.core.serialization;

import java.io.*;

public class SerializationExample {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        SessionData sessionData = new SessionData("u100", "ADMIN");

        byte[] bytes;
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(sessionData);
            bytes = bos.toByteArray();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            SessionData restored = (SessionData) ois.readObject();
            System.out.println("Restored: " + restored);
        }
    }
}

class SessionData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final String userId;
    private final String role;

    SessionData(String userId, String role) {
        this.userId = userId;
        this.role = role;
    }

    @Override
    public String toString() {
        return "SessionData{userId='" + userId + "', role='" + role + "'}";
    }
}
