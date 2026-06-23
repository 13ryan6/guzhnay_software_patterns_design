package com.patterns.strategy.logistics;

/**
 * PATRON: STRATEGY
 * La planificacion del envio (LogisticsPlanner) siempre es la misma;
 * lo unico que varia es el medio de transporte usado para entregar.
 */
public interface TransportStrategy {
    String deliver();
}
