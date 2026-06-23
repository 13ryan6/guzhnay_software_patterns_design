package com.patterns.strategy.enemy;

/**
 * PATRON: STRATEGY
 * Cada comportamiento es un algoritmo de decision intercambiable. El
 * enemigo delega en esta interfaz y puede cambiar de estrategia en
 * caliente, mientras la partida esta en curso.
 */
public interface EnemyBehavior {
    String act();
}
