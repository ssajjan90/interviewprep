package com.interviewprep.patterns.behavioral.state;

public class StateExample {
    public static void main(String[] args) {
        OrderContext order = new OrderContext();
        order.next();
        order.next();
    }
}

interface OrderState { void next(OrderContext ctx); }
class CreatedState implements OrderState {
    public void next(OrderContext ctx){ System.out.println("Created -> Paid"); ctx.setState(new PaidState()); }
}
class PaidState implements OrderState {
    public void next(OrderContext ctx){ System.out.println("Paid -> Shipped"); ctx.setState(new ShippedState()); }
}
class ShippedState implements OrderState {
    public void next(OrderContext ctx){ System.out.println("Already shipped"); }
}
class OrderContext {
    private OrderState state = new CreatedState();
    void setState(OrderState state){ this.state = state; }
    void next(){ state.next(this); }
}
