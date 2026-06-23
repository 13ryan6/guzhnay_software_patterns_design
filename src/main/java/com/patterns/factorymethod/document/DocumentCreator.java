package com.patterns.factorymethod.document;

/**
 * PATRON: FACTORY METHOD
 * El flujo "crear, configurar y abrir" (createNewDocument) es identico
 * para todos los tipos. El metodo abstracto createDocument() es el
 * "factory method": cada subclase decide que documento concreto
 * se instancia.
 */
public abstract class DocumentCreator {

    protected abstract Document createDocument();

    public final Document createNewDocument() {
        Document doc = createDocument(); // factory method
        doc.configure();
        doc.open();
        return doc;
    }
}
