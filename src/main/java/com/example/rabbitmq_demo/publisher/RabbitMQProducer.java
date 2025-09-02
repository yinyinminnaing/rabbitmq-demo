package com.example.rabbitmq_demo.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    private static final Logger LOGGER= LoggerFactory.getLogger(RabbitMQProducer.class);

    @Value("${booking.exchange.name}")
    private String exchange;

    @Value("${booking.routing.key}")
    private String routingKey;

    private RabbitTemplate rabbitTemplate;

    public RabbitMQProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String message){
        LOGGER.info("Message sent to RabbitMQ: {}", message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }
}
