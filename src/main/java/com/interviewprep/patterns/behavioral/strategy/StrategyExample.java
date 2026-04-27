package com.interviewprep.patterns.behavioral.strategy;

public class StrategyExample {
    public static void main(String[] args) {
        DiscountContext ctx = new DiscountContext(new FestivalDiscount());
        System.out.println(ctx.apply(1000));
    }
}

interface DiscountStrategy { int apply(int amount); }
class FestivalDiscount implements DiscountStrategy { public int apply(int amount){ return amount - 200; } }
class LoyaltyDiscount implements DiscountStrategy { public int apply(int amount){ return amount - 100; } }
class DiscountContext {
    private final DiscountStrategy strategy;
    DiscountContext(DiscountStrategy strategy){ this.strategy = strategy; }
    int apply(int amount){ return strategy.apply(amount); }
}
