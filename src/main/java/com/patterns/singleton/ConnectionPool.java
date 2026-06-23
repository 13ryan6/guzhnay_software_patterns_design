package com.patterns.singleton;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * PATRON: SINGLETON
 * Un pool de conexiones es costoso de crear y debe ser compartido por todos
 * los modulos de la aplicacion. Se usa "lazy initialization" con doble
 * verificacion (double-checked locking) para que sea thread-safe sin pagar
 * el costo de sincronizar cada llamada a getInstance().
 */
public final class ConnectionPool {

    private static volatile ConnectionPool instance;
    private final AtomicInteger connectionsCreated = new AtomicInteger(0);
    private final int maxConnections;

    private ConnectionPool(int maxConnections) {
        this.maxConnections = maxConnections;
        System.out.println("[ConnectionPool] Creando pool costoso con " + maxConnections + " conexiones...");
    }

    public static ConnectionPool getInstance() {
        if (instance == null) {
            synchronized (ConnectionPool.class) {
                if (instance == null) {
                    instance = new ConnectionPool(10);
                }
            }
        }
        return instance;
    }

    public String getConnection() {
        int id = connectionsCreated.incrementAndGet();
        return "Connection-" + id + " (pool max=" + maxConnections + ")";
    }
}
