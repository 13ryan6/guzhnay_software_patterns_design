package com.patterns.factorymethod.document;

public class ResumeCreator extends DocumentCreator {
    protected Document createDocument() { return new Resume(); }
}
