package com.patterns.abstractfactory.cloud;

public class AWSFactory implements CloudProviderFactory {
    public Storage createStorage() { return new AWSStorage(); }
    public MessageQueue createQueue() { return new AWSQueue(); }
    public Database createDatabase() { return new AWSDatabase(); }
}
