package com.social.userservice;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String USER_EXCHANGE = "user.exchange";
    public static final String USER_CREATED_ROUTING = "user.route";

    public static final String POST_EXCHANGE = "post.exchange";
    public static final String POST_CREATED_ROUTING = "POST.ROUTE";

    public static final String FEED_USER_QUEUE = "fee.user.queue";
    public static final String FEED_POST_QUEUE = "fee.post.queue";

    @Bean
    public TopicExchange userExchange(){
        return new TopicExchange(USER_EXCHANGE);
    }
    @Bean
    public TopicExchange postExchange(){
        return new TopicExchange(POST_EXCHANGE);
    }

    @Bean
    public Queue feedUser(){
        return new Queue(FEED_USER_QUEUE);
    }

    @Bean
    public Queue feedPost(){
        return new Queue(FEED_POST_QUEUE);
    }

    @Bean
    public Binding userBinding(){
        return BindingBuilder.bind(feedUser())
                            .to(userExchange())
                            .with(USER_CREATED_ROUTING);
    }

    @Bean
    public Binding postBinding(){
        return BindingBuilder.bind(feedPost())
                            .to(postExchange())
                            .with(POST_CREATED_ROUTING);
    }
}
