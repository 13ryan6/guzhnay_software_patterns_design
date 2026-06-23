package com.patterns.abstractfactory.cloud;

public class AWSQueue implements MessageQueue {
    public void publish(String message) {
        System.out.println("[AWS SQS] Publicando mensaje: " + message);
    }
}
