package com.patterns.strategy.enemy;

public class Enemy {
    private String name;
    private EnemyBehavior behavior;

    public Enemy(String name, EnemyBehavior behavior) {
        this.name = name;
        this.behavior = behavior;
    }

    // El comportamiento puede cambiar mientras la partida esta en curso
    public void setBehavior(EnemyBehavior behavior) {
        this.behavior = behavior;
    }

    public void performTurn() {
        System.out.println("[Enemy] " + name + " -> " + behavior.act());
    }
}
