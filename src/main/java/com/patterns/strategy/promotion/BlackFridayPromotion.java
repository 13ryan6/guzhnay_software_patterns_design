package com.patterns.strategy.promotion;

public class BlackFridayPromotion implements PromotionStrategy {
    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.60; // 40% de descuento
    }

    @Override
    public String getName() {
        return "Black Friday (-40%)";
    }
}
