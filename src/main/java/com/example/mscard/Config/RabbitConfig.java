package com.example.mscard.Config;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;

public class RabbitConfig {
    public static final String QUEUE_NAME = "ms-card.queue";
    public static final String EXCHANGE_NAME = "ms-card.exchange";
    public static final String ROUTING_KEY = "ms-card.routing";

    @Bean
    public Queue msCardQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public DirectExchange msCardExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding msCardBinding() {
        return BindingBuilder
                .bind(msCardQueue())
                .to(msCardExchange())
                .with(ROUTING_KEY);
    }
}
