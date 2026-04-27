package com.interviewprep.patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Queue;

public class CommandExample {
    public static void main(String[] args) {
        Queue<Command> queue = new ArrayDeque<>();
        queue.add(new SendEmailCommand());
        queue.add(new GenerateInvoiceCommand());
        while (!queue.isEmpty()) queue.poll().execute();
    }
}

interface Command { void execute(); }
class SendEmailCommand implements Command { public void execute(){ System.out.println("Email sent"); } }
class GenerateInvoiceCommand implements Command { public void execute(){ System.out.println("Invoice generated"); } }
