package com.example;

public class EmailSender implements MessageSender {

    @Override
    public void sendMessage() {
        System.out.println("email");
    }
}
