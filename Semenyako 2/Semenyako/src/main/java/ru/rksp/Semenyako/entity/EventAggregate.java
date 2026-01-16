package ru.rksp.Semenyako.entity;

import java.time.LocalDateTime;

public class EventAggregate {
    
    private LocalDateTime recordDateAndTime;
    private Long recordCount;
    
    public EventAggregate() {
    }
    
    public EventAggregate(LocalDateTime recordDateAndTime, Long recordCount) {
        this.recordDateAndTime = recordDateAndTime;
        this.recordCount = recordCount;
    }
    
    public LocalDateTime getRecordDateAndTime() {
        return recordDateAndTime;
    }
    
    public void setRecordDateAndTime(LocalDateTime recordDateAndTime) {
        this.recordDateAndTime = recordDateAndTime;
    }
    
    public Long getRecordCount() {
        return recordCount;
    }
    
    public void setRecordCount(Long recordCount) {
        this.recordCount = recordCount;
    }
}
