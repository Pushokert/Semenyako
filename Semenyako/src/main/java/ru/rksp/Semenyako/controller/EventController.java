package ru.rksp.Semenyako.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rksp.Semenyako.service.EventService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Events API", description = "API для работы с событиями")
public class EventController {

    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/events")
    @Operation(summary = "Отправка события", description = "Принимает событие и отправляет его в RabbitMQ очередь events.raw")
    public ResponseEntity<String> createEvent(@RequestBody Map<String, Object> event) {
        try {
            eventService.sendEventToQueue(event);
            return ResponseEntity.ok("Событие успешно отправлено в очередь");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка при отправке события: " + e.getMessage());
        }
    }
}
