package com.social.postservice.service;

import com.social.postservice.RabbitMQConfig;
import com.social.postservice.domain.Post;
import event.PostCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    public final RabbitTemplate rabbitTemplate;

    public PostService(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate = rabbitTemplate;
    }

    public Post postCreate(Post post){
        //save post in the database

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.POST_EXCHANGE,
                RabbitMQConfig.POST_CREATED_ROUTING,
                new PostCreatedEvent(post.getPostId(), post.getUserId(), post.getContent())
        );

        return post;
    }
}
