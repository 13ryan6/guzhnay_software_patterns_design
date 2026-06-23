package com.patterns.strategy.enemy;

public class DefensiveBehavior implements EnemyBehavior {
    @Override
    public String act() {
        return "se cubre y espera una apertura";
    }
}
