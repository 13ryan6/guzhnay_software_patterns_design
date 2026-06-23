package com.patterns.strategy.logistics;

/**
 * El flujo de planificacion es siempre el mismo: solo se instancia
 * (inyecta) el TransportStrategy adecuado segun la ruta.
 */
public class LogisticsPlanner {
    private TransportStrategy transport;

    public LogisticsPlanner(TransportStrategy transport) {
        this.transport = transport;
    }

    public void setTransport(TransportStrategy transport) {
        this.transport = transport;
    }

    public void planShipment(String route) {
        System.out.println("[LogisticsPlanner] Ruta: " + route + " -> " + transport.deliver());
    }
}
