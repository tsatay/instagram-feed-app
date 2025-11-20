package com.social.feedservice.service;

import event.UserCreatedEvent;

public class FeedUserEventListener {

    public void handleUserEvent(UserCreatedEvent event){
        System.out.println("Feed receive User:"+ event.getUsername());

        if (event.getUsername().isEmpty()){
            throw  new RuntimeException("Invalid User payload - send to DLQ");
        }

    }
}
