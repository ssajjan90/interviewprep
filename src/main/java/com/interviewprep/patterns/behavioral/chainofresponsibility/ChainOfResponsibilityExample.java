package com.interviewprep.patterns.behavioral.chainofresponsibility;

public class ChainOfResponsibilityExample {
    public static void main(String[] args) {
        Handler chain = new AuthHandler(new ValidationHandler(new BusinessHandler(null)));
        chain.handle("valid-token", "payload");
    }
}

abstract class Handler {
    private final Handler next;
    Handler(Handler next){ this.next = next; }
    public void handle(String token, String payload){
        if (process(token, payload) && next != null) next.handle(token, payload);
    }
    protected abstract boolean process(String token, String payload);
}

class AuthHandler extends Handler {
    AuthHandler(Handler next){ super(next); }
    protected boolean process(String token, String payload){ System.out.println("Auth success"); return true; }
}
class ValidationHandler extends Handler {
    ValidationHandler(Handler next){ super(next); }
    protected boolean process(String token, String payload){ System.out.println("Validation success"); return true; }
}
class BusinessHandler extends Handler {
    BusinessHandler(Handler next){ super(next); }
    protected boolean process(String token, String payload){ System.out.println("Business handled"); return true; }
}
