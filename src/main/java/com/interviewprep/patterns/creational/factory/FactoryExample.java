package com.interviewprep.patterns.creational.factory;

public class FactoryExample {
    public static void main(String[] args) {
        Notification notification = NotificationFactory.create("EMAIL");
        notification.send("Interview prep started");
    }
}

interface Notification { void send(String message); }
class EmailNotification implements Notification { public void send(String m){ System.out.println("Email: " + m);} }
class SmsNotification implements Notification { public void send(String m){ System.out.println("SMS: " + m);} }

class NotificationFactory {
    static Notification create(String type) {
        return "SMS".equalsIgnoreCase(type) ? new SmsNotification() : new EmailNotification();
    }
}
