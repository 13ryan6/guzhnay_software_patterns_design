package com.patterns.abstractfactory.cloud;

public class AzureFactory implements CloudProviderFactory {
    public Storage createStorage() { return new AzureStorage(); }
    public MessageQueue createQueue() { return new AzureQueue(); }
    public Database createDatabase() { return new AzureDatabase(); }
}
