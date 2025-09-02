package com.example.rabbitmq_demo.controller;

import com.example.rabbitmq_demo.dto.User;
import com.example.rabbitmq_demo.publisher.RabbitMQJsonProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class JsonMessageController {

    private RabbitMQJsonProducer rabbitMQJsonProducer;

    public JsonMessageController(RabbitMQJsonProducer rabbitMQJsonProducer){
        this.rabbitMQJsonProducer=rabbitMQJsonProducer;
    }


    //http://localhost:8080/api/v1/publish
   @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user){
        rabbitMQJsonProducer.sendJsonMessage(user);
        return ResponseEntity.ok("Message sent successfully");
    }
}
