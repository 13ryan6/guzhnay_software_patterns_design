package com.patterns.strategy.promotion;

/**
 * El checkout NUNCA conoce los detalles de cada promocion: solo conoce
 * la interfaz PromotionStrategy. Cambiar de promocion = cambiar la
 * estrategia inyectada, sin tocar esta clase.
 */
public class Checkout {
    private PromotionStrategy promotion;

    public Checkout(PromotionStrategy promotion) {
        this.promotion = promotion;
    }

    public void setPromotion(PromotionStrategy promotion) {
        this.promotion = promotion;
    }

    public double calculateFinalPrice(double subtotal) {
        double total = promotion.applyDiscount(subtotal);
        System.out.printf("[Checkout] Subtotal: $%.2f | Promo: %s | Total: $%.2f%n",
                subtotal, promotion.getName(), total);
        return total;
    }
}
