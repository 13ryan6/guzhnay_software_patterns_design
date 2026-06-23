package com.patterns.adapter.tax;

/**
 * Adapter: traduce la interfaz que tu sistema de facturacion conoce
 * (TaxValidator) hacia la interfaz incompatible del servicio del
 * gobierno (GovernmentTaxService), sin modificar ese servicio.
 */
public class GovTaxAdapter implements TaxValidator {

    private final GovernmentTaxService legacyService;

    public GovTaxAdapter(GovernmentTaxService legacyService) {
        this.legacyService = legacyService;
    }

    @Override
    public boolean validateInvoice(String invoiceId, double amount) {
        long centavos = Math.round(amount * 100);
        String payload = invoiceId + "|" + centavos;
        String result = legacyService.checkTributario(payload);
        return "OK".equals(result);
    }
}
