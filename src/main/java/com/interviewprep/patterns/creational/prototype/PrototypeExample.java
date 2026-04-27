package com.interviewprep.patterns.creational.prototype;

public class PrototypeExample {
    public static void main(String[] args) {
        ReportTemplate original = new ReportTemplate("Daily Sales", "header-v1");
        ReportTemplate clone = original.copy();
        System.out.println(clone);
    }
}

class ReportTemplate {
    private final String title;
    private final String header;
    ReportTemplate(String title, String header) { this.title = title; this.header = header; }
    ReportTemplate copy() { return new ReportTemplate(title, header); }
    @Override public String toString() { return "ReportTemplate{" + title + "," + header + "}"; }
}
