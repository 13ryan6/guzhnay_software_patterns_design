package com.patterns.factorymethod.document;

public class Letter extends Document {
    public void configure() { System.out.println("[Letter] Configurando margenes y encabezado de carta"); }
    public void open() { System.out.println("[Letter] Abriendo carta en el editor"); }
}
