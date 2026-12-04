package com.example;

public class sms  implements MessageSender{
    @Override
    public void sendMessage() {
        System.out.println("sms");
    }
}
