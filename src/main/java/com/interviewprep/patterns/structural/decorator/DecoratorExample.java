package com.interviewprep.patterns.structural.decorator;

public class DecoratorExample {
    public static void main(String[] args) {
        DataSource ds = new CompressionDecorator(new LoggingDecorator(new FileDataSource()));
        ds.write("interview data");
    }
}

interface DataSource { void write(String data); }
class FileDataSource implements DataSource { public void write(String data){ System.out.println("Writing: " + data);} }
abstract class DataSourceDecorator implements DataSource {
    protected final DataSource wrappee;
    DataSourceDecorator(DataSource wrappee){ this.wrappee = wrappee; }
}
class LoggingDecorator extends DataSourceDecorator {
    LoggingDecorator(DataSource w){ super(w); }
    public void write(String data){ System.out.println("log-> writing data"); wrappee.write(data); }
}
class CompressionDecorator extends DataSourceDecorator {
    CompressionDecorator(DataSource w){ super(w); }
    public void write(String data){ wrappee.write("compressed(" + data + ")"); }
}
