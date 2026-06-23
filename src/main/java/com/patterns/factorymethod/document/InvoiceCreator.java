package com.patterns.factorymethod.document;

public class InvoiceCreator extends DocumentCreator {
    protected Document createDocument() { return new Invoice(); }
}
