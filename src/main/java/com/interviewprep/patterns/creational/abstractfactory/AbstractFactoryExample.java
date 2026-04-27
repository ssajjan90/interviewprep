package com.interviewprep.patterns.creational.abstractfactory;

public class AbstractFactoryExample {
    public static void main(String[] args) {
        DbFactory factory = new PostgresFactory();
        factory.createConnection().connect();
        factory.createRepository().save();
    }
}

interface Connection { void connect(); }
interface Repository { void save(); }
interface DbFactory { Connection createConnection(); Repository createRepository(); }

class PostgresFactory implements DbFactory {
    public Connection createConnection() { return () -> System.out.println("Postgres connected"); }
    public Repository createRepository() { return () -> System.out.println("Postgres repository save"); }
}
