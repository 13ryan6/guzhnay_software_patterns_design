package com.patterns.abstractfactory.cloud;

public class AzureStorage implements Storage {
    public void save(String file) {
        System.out.println("[Azure Blob Storage] Guardando archivo: " + file);
    }
}
