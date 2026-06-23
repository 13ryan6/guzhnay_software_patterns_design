package com.patterns.strategy.enemy;

import java.util.Random;

public class RandomBehavior implements EnemyBehavior {
    private final Random random = new Random();

    @Override
    public String act() {
        String[] acciones = {"avanza", "retrocede", "ataca", "espera"};
        return "accion aleatoria: " + acciones[random.nextInt(acciones.length)];
    }
}
