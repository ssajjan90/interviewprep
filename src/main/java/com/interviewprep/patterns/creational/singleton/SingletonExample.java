package com.interviewprep.patterns.creational.singleton;

public class SingletonExample {
    public static void main(String[] args) {
        ConfigurationManager a = ConfigurationManager.getInstance();
        ConfigurationManager b = ConfigurationManager.getInstance();
        System.out.println("Same instance: " + (a == b));
    }
}

class ConfigurationManager {
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();
    private ConfigurationManager() {}
    public static ConfigurationManager getInstance() { return INSTANCE; }
}
