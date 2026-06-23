package com.patterns.strategy.logistics;

public class RoadTransport implements TransportStrategy {
    @Override
    public String deliver() {
        return "Entrega por camion (terrestre)";
    }
}
