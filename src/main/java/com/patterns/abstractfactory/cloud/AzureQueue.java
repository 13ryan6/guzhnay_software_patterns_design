package com.patterns.abstractfactory.cloud;

public class AzureQueue implements MessageQueue {
    public void publish(String message) {
        System.out.println("[Azure Service Bus] Publicando mensaje: " + message);
    }
}
