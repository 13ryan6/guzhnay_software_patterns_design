package com.patterns.factorymethod.document;

public class LetterCreator extends DocumentCreator {
    protected Document createDocument() { return new Letter(); }
}
