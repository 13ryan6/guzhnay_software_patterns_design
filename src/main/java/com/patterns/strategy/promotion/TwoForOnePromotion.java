package com.patterns.strategy.promotion;

public class TwoForOnePromotion implements PromotionStrategy {
    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.50; // 2x1 equivalente a 50% en el agregado
    }

    @Override
    public String getName() {
        return "2x1";
    }
}
