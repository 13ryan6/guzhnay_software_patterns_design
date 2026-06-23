package com.patterns.abstractfactory.cloud;

public class AWSStorage implements Storage {
    public void save(String file) {
        System.out.println("[AWS S3] Guardando archivo: " + file);
    }
}
