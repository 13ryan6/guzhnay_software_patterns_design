package com.patterns.factorymethod.document;

public class Resume extends Document {
    public void configure() { System.out.println("[Resume] Configurando secciones del curriculum"); }
    public void open() { System.out.println("[Resume] Abriendo curriculum en el editor"); }
}
