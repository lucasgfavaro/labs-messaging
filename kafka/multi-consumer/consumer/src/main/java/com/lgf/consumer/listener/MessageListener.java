package com.lgf.consumer.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lgf.consumer.dto.Message;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Log4j2
@Service
@AllArgsConstructor
public class MessageListener {

    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "${topic.name}")
    public void listen(String m) throws JsonProcessingException {
        Message message = objectMapper.readValue(m, Message.class);
        log.info("Mensaje recibido: {}", message);
    }
}