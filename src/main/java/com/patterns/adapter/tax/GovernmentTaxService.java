package com.patterns.adapter.tax;

/**
 * Servicio externo del gobierno (Adaptee). Su firma y formato de datos
 * son totalmente distintos a los tuyos y NO PUEDES modificarlo.
 */
public class GovernmentTaxService {

    // Firma distinta: recibe un solo String con formato propietario
    // "ID|MONTO_EN_CENTAVOS"
    public String checkTributario(String payload) {
        String[] parts = payload.split("\\|");
        String id = parts[0];
        long centavos = Long.parseLong(parts[1]);
        System.out.println("[GovernmentTaxService] Validando " + id + " por " + centavos + " centavos...");
        // El servicio del gobierno responde con "OK" o "FAIL"
        return centavos > 0 ? "OK" : "FAIL";
    }
}
