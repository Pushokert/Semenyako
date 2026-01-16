package ru.rksp.Semenyako.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.rksp.Semenyako.entity.EventAggregate;
import ru.rksp.Semenyako.entity.StudentEvent;
import ru.rksp.Semenyako.repository.StudentEventRepository;

import java.time.LocalDateTime;

@Service
public class EventService {
    
    @Autowired
    private StudentEventRepository studentEventRepository;
    
    @Autowired
    private ClickHouseService clickHouseService;
    
    public void saveEvent(StudentEvent event) {
        studentEventRepository.save(event);
    }
    
    public void saveEventCount() {
        long count = studentEventRepository.count();
        EventAggregate aggregate = new EventAggregate(LocalDateTime.now(), count);
        clickHouseService.saveEventAggregate(aggregate);
    }
}
