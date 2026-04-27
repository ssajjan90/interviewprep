package com.interviewprep.patterns.creational.builder;

public class BuilderExample {
    public static void main(String[] args) {
        ApiRequest request = new ApiRequest.Builder("/orders")
                .method("POST")
                .timeoutMs(3000)
                .build();
        System.out.println(request);
    }
}

class ApiRequest {
    private final String path;
    private final String method;
    private final int timeoutMs;

    private ApiRequest(Builder b) { this.path = b.path; this.method = b.method; this.timeoutMs = b.timeoutMs; }

    static class Builder {
        private final String path;
        private String method = "GET";
        private int timeoutMs = 1000;
        Builder(String path) { this.path = path; }
        Builder method(String method) { this.method = method; return this; }
        Builder timeoutMs(int timeoutMs) { this.timeoutMs = timeoutMs; return this; }
        ApiRequest build() { return new ApiRequest(this); }
    }

    @Override
    public String toString() { return "ApiRequest{" + path + "," + method + "," + timeoutMs + "}"; }
}
