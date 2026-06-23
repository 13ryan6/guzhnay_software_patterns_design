package com.patterns.abstractfactory.cloud;

public class AWSDatabase implements Database {
    public void query(String sql) {
        System.out.println("[AWS RDS] Ejecutando query: " + sql);
    }
}
