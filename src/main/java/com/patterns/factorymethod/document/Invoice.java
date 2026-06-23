package com.patterns.factorymethod.document;

public class Invoice extends Document {
    public void configure() { System.out.println("[Invoice] Configurando datos tributarios de factura"); }
    public void open() { System.out.println("[Invoice] Abriendo factura en el editor"); }
}
