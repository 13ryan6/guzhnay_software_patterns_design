package com.patterns.strategy.promotion;

/**
 * PATRON: STRATEGY
 * Interfaz comun para todas las promociones. Marketing puede crear nuevas
 * promociones implementando esta interfaz, sin tocar el checkout.
 */
public interface PromotionStrategy {
    double applyDiscount(double subtotal);
    String getName();
}
