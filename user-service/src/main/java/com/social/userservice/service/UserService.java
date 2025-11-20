package com.social.userservice.service;

import com.social.userservice.RabbitMQConfig;
import com.social.userservice.domain.User;
import event.UserCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final RabbitTemplate rabbitTemplate;

    public UserService(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }

    public User userCreate(User user){
        //save the user in the database


        rabbitTemplate.convertAndSend(
                RabbitMQConfig.USER_EXCHANGE,
                RabbitMQConfig.USER_CREATED_ROUTING,
                new UserCreatedEvent(user.getUseId(),user.getUsername())
        );
        return user;
    }
}
