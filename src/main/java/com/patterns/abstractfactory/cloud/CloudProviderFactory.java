package com.patterns.abstractfactory.cloud;

/**
 * PATRON: ABSTRACT FACTORY
 * Fabrica abstracta que crea una FAMILIA de productos relacionados
 * (Storage, MessageQueue, Database) coherente con un solo proveedor.
 * Garantiza que nunca se mezclen piezas de AWS con piezas de Azure.
 */
public interface CloudProviderFactory {
    Storage createStorage();
    MessageQueue createQueue();
    Database createDatabase();
}
