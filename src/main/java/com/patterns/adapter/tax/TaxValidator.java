package com.patterns.adapter.tax;

/**
 * PATRON: ADAPTER
 * Esta es la interfaz que TU sistema de facturacion espera usar
 * (Target). Es propia, simple y estable.
 */
public interface TaxValidator {
    boolean validateInvoice(String invoiceId, double amount);
}
