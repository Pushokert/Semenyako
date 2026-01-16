package ru.rksp.Semenyako.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.rksp.Semenyako.config.RabbitMQConfig;
import ru.rksp.Semenyako.entity.StudentEvent;
import ru.rksp.Semenyako.service.EventService;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class EventListener {
    
    private static final Logger logger = LoggerFactory.getLogger(EventListener.class);
    
    @Autowired
    private EventService eventService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void handleEvent(String message) {
        try {
            logger.info("Received message from events.raw: {}", message);
            
            @SuppressWarnings("unchecked")
            Map<String, Object> eventData = objectMapper.readValue(message, Map.class);
            
            StudentEvent event = new StudentEvent(
                (String) eventData.get("surname"),
                (String) eventData.get("name"),
                (String) eventData.get("group"),
                parseDateTime(eventData.get("eventDate"))
            );
            
            eventService.saveEvent(event);
            logger.info("Event saved to PostgreSQL: {}", event);
            
        } catch (Exception e) {
            logger.error("Error processing event: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to process event", e);
        }
    }
    
    private LocalDateTime parseDateTime(Object dateTime) {
        if (dateTime == null) {
            return LocalDateTime.now();
        }
        if (dateTime instanceof String) {
            return LocalDateTime.parse((String) dateTime);
        }
        return LocalDateTime.now();
    }
}
