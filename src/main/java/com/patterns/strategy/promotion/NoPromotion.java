package com.patterns.strategy.promotion;

public class NoPromotion implements PromotionStrategy {
    @Override
    public double applyDiscount(double subtotal) {
        return subtotal;
    }

    @Override
    public String getName() {
        return "Sin promocion";
    }
}
