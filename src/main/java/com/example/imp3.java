package com.example;

public class imp3 {
    private MessageSender messageSender;
    imp3(MessageSender messageSender) {
        this.messageSender = messageSender;
        System.out.println(messageSender.getClass().getSimpleName());
    }
}
