package ru.rksp.Semenyako.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.rksp.Semenyako.service.EventService;

@RestController
@RequestMapping("/api/v1/events")
@Tag(name = "Events API", description = "API for managing student events")
public class EventController {
    
    @Autowired
    private EventService eventService;
    
    @PostMapping("/count")
    @Operation(summary = "Get event count and save to ClickHouse", 
               description = "Retrieves the count of records from PostgreSQL and writes it to ClickHouse")
    public ResponseEntity<String> getEventCount() {
        try {
            eventService.saveEventCount();
            return ResponseEntity.ok("Event count successfully saved to ClickHouse");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body("Error processing event count: " + e.getMessage());
        }
    }
}
