package com.lgf.producer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.lgf.producer.dto.Message;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.UUID;


@Service
@Log4j2
public class MessageProducer {

    private final KafkaTemplate<String, Message> kafkaTemplate;
    private final String topic;
    private final ObjectMapper objectMapper;

    public MessageProducer(
            KafkaTemplate<String, Message> kafkaTemplate,
            @Value("${topic.name}") String topic,
            ObjectMapper objectMapper
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
        this.objectMapper = objectMapper;
    }

    public void send(Message message) throws JsonProcessingException {
        log.info("Producing message: {}", message.toString());
        kafkaTemplate.send(topic, message.getId(), message).whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println(
                        "KEY=" + message.getId()+
                                " PARTITION=" + result.getRecordMetadata().partition()
                );
            }
        });;
    }

    public void sendMany(int quantity) {
        for (int i = 0; i < quantity; i++) {
            Message message = new Message(UUID.randomUUID().toString(), "Message number " + i);
            try {
                send(message);
            } catch (JsonProcessingException e) {
                log.error("Failed to send message: {}", message.toString(), e);
            }
        }
    }
}