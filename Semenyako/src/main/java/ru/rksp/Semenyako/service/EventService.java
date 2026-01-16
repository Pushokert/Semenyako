package ru.rksp.Semenyako.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EventService {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private static final String QUEUE_NAME = "events.raw";

    @Autowired
    public EventService(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendEventToQueue(Map<String, Object> event) throws JsonProcessingException {
        String message = objectMapper.writeValueAsString(event);
        rabbitTemplate.convertAndSend(QUEUE_NAME, message);
    }
}
