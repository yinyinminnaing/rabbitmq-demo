package com.example.rabbitmq_demo.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${booking.queue.name}")
    private String bookingQueue;
    @Value("${booking.queue.json.name}")
    private String bookingJsonQueue;
    @Value("${booking.exchange.name}")
    private String exchange;
    @Value("${booking.routing.key}")
    private String bookingRoutingKey;
    @Value("${booking.routing.json.key}")
    private String bookingJsonRoutingKey;


    @Bean
    public Queue queue(){
        return new Queue(bookingQueue);
    }

    @Bean
    public Queue jsonQueue(){
        return new Queue(bookingJsonQueue);
    }

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchange);
    }

    @Bean
    public Binding binding(){
        return BindingBuilder
                .bind(queue())
                .to(exchange())
                .with(bookingRoutingKey);
    }

    @Bean
    public Binding jsonBinding(){
        return BindingBuilder
                .bind(jsonQueue())
                .to(exchange())
                .with(bookingJsonRoutingKey);
    }

    @Bean
    public MessageConverter convertMessage(){
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate= new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(convertMessage());
        return rabbitTemplate;
    }


}
