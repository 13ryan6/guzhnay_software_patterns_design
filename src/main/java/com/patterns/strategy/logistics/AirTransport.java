package com.patterns.strategy.logistics;

public class AirTransport implements TransportStrategy {
    @Override
    public String deliver() {
        return "Entrega por avion (aereo)";
    }
}
