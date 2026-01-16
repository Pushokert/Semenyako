package ru.rksp.Semenyako.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "сырые_события_студентов")
public class StudentEvent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "идентификатор")
    private Long identifier;
    
    @Column(name = "фамилия")
    private String surname;
    
    @Column(name = "имя")
    private String name;
    
    @Column(name = "группа")
    private String group;
    
    @Column(name = "дата_события")
    private LocalDateTime eventDate;
    
    @Column(name = "время_получения")
    private LocalDateTime receptionTime;
    
    public StudentEvent() {
    }
    
    public StudentEvent(String surname, String name, String group, LocalDateTime eventDate) {
        this.surname = surname;
        this.name = name;
        this.group = group;
        this.eventDate = eventDate;
        this.receptionTime = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getIdentifier() {
        return identifier;
    }
    
    public void setIdentifier(Long identifier) {
        this.identifier = identifier;
    }
    
    public String getSurname() {
        return surname;
    }
    
    public void setSurname(String surname) {
        this.surname = surname;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getGroup() {
        return group;
    }
    
    public void setGroup(String group) {
        this.group = group;
    }
    
    public LocalDateTime getEventDate() {
        return eventDate;
    }
    
    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }
    
    public LocalDateTime getReceptionTime() {
        return receptionTime;
    }
    
    public void setReceptionTime(LocalDateTime receptionTime) {
        this.receptionTime = receptionTime;
    }
}
