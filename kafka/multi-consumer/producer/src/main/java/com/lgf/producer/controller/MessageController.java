package com.lgf.producer.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.lgf.producer.dto.Message;
import com.lgf.producer.service.MessageProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageProducer producer;

    public MessageController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public void send(@RequestBody Message message) throws JsonProcessingException {
        producer.send(message);
    }

    @PostMapping("/many")
    public void sendMany(@RequestBody int quantity) throws JsonProcessingException {
        producer.sendMany(quantity);
    }
}