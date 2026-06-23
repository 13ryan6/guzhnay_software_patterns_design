package com.patterns.strategy.logistics;

public class SeaTransport implements TransportStrategy {
    @Override
    public String deliver() {
        return "Entrega por barco (maritimo)";
    }
}
