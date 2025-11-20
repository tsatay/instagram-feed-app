package com.social.feedservice;

import com.rabbitmq.client.AMQP;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String USER_EXCHANGE = "user.exchange";
    public static final String USER_CREATED_ROUTING = "user.created";

    public static final String POST_EXCHANGE = "post.exchange";
    public static final String POST_CREATED_ROUTING = "post.created";

    public static final String FEED_USER_QUEUE = "feed.user.queue";
    public static final String FEED_POST_QUEUE = "feed.post.queue";

    public static final String DLX = "feed.dlx";
    public static final String FEED_USER_DQ = "feed.user.queue.dlq";
    public static final String FEED_POST_DQ = "feed.post.queue.dlq";

    public static final String FEED_USER_DQL_ROUTING = "feed.user.dlq";
    public static final String FEED_POST_DQL_ROUTING = "feed.post.dlq";

    @Bean
    public TopicExchange deadLetterExchange(){
            return new TopicExchange(DLX);
    }

    @Bean
    public TopicExchange userExchange(){
        return new TopicExchange(USER_EXCHANGE);
    }
    @Bean
    public TopicExchange postExchange(){
        return new TopicExchange(POST_EXCHANGE);
    }


    @Bean
    public Queue feedUserDLQ(){
        return new Queue(FEED_USER_DQ);
    }

    @Bean
    public Queue feedPostDLQ(){
        return new Queue(FEED_POST_DQ);
    }

    @Bean
    public Binding feedUserDLQBinding(){
        return BindingBuilder.bind(feedUserDLQ())
                             .to(deadLetterExchange())
                             .with(FEED_USER_DQL_ROUTING);
    }

    @Bean
    public Binding feedPostDLQBinding(){
        return BindingBuilder.bind(feedPostDLQ())
                             .to(deadLetterExchange())
                             .with(FEED_POST_DQL_ROUTING);
    }

    // === NORMAL QUEUE WITH DLQ CONFIG ===

    @Bean
    public Queue feedUserQueue(){
        return QueueBuilder.durable(FEED_USER_QUEUE)
                           .withArgument("x-dead-letter-exchange",DLX)
                           .withArgument("x-dead-letter-exchange", FEED_USER_DQL_ROUTING)
                           .build();
    }

    @Bean
    public Queue feedPostQueue(){
        return QueueBuilder.durable(FEED_POST_QUEUE)
                           .withArgument("x-dead-letter-exchange", DLX)
                           .withArgument("x-dead-letter-exchange", FEED_POST_DQL_ROUTING)
                           .build();

    }

    @Bean
    public Binding userBinding(){
        return BindingBuilder.bind(feedUserQueue())
                             .to(userExchange())
                             .with(USER_CREATED_ROUTING);
    }

    @Bean
    public Binding postBinding(){
        return BindingBuilder.bind(feedPostQueue())
                             .to(postExchange())
                             .with(POST_CREATED_ROUTING);
    }

}
