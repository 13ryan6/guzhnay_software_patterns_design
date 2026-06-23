package com.patterns.abstractfactory.cloud;

public class AzureDatabase implements Database {
    public void query(String sql) {
        System.out.println("[Azure SQL Database] Ejecutando query: " + sql);
    }
}
