package com.interviewprep.patterns.behavioral.templatemethod;

public class TemplateMethodExample {
    public static void main(String[] args) {
        DataProcessor processor = new CsvDataProcessor();
        processor.process();
    }
}

abstract class DataProcessor {
    public final void process() {
        read();
        transform();
        write();
    }
    abstract void read();
    abstract void transform();
    abstract void write();
}

class CsvDataProcessor extends DataProcessor {
    void read(){ System.out.println("Read CSV"); }
    void transform(){ System.out.println("Transform data"); }
    void write(){ System.out.println("Write DB"); }
}
