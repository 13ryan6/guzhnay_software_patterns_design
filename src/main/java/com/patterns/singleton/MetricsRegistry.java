package com.patterns.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * PATRON: SINGLETON
 * Registro central de metricas: contadores y tiempos. Debe existir una
 * unica instancia accesible globalmente para que todos los modulos
 * acumulen sobre el mismo estado.
 */
public final class MetricsRegistry {

    private static final MetricsRegistry INSTANCE = new MetricsRegistry();

    private final Map<String, Long> counters = new ConcurrentHashMap<>();
    private final Map<String, Long> timersMs = new ConcurrentHashMap<>();

    private MetricsRegistry() { }

    public static MetricsRegistry getInstance() {
        return INSTANCE;
    }

    public void increment(String counterName) {
        counters.merge(counterName, 1L, Long::sum);
    }

    public void recordTime(String timerName, long millis) {
        timersMs.merge(timerName, millis, Long::sum);
    }

    public void printReport() {
        System.out.println("[MetricsRegistry] Contadores: " + counters);
        System.out.println("[MetricsRegistry] Tiempos(ms): " + timersMs);
    }
}
