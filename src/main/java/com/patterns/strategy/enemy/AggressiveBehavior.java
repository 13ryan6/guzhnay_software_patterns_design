package com.patterns.strategy.enemy;

public class AggressiveBehavior implements EnemyBehavior {
    @Override
    public String act() {
        return "ataca directamente al jugador";
    }
}
