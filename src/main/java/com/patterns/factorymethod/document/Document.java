package com.patterns.factorymethod.document;

/**
 * Producto abstracto: todo documento se configura y abre igual,
 * pero su contenido especifico varia segun el tipo concreto.
 */
public abstract class Document {
    public abstract void configure();
    public abstract void open();
}
