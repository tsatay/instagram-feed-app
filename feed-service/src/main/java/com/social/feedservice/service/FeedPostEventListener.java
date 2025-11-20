package com.social.feedservice.service;

import com.social.feedservice.RabbitMQConfig;
import event.PostCreatedEvent;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class FeedPostEventListener  {

    @RabbitListener(queues = RabbitMQConfig.FEED_POST_QUEUE)
    public void handlePostEvent(PostCreatedEvent event){
        System.out.println("Feed receive Post: " + event.getPostId());
    }
}
