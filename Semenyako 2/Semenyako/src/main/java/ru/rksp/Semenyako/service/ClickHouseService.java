package ru.rksp.Semenyako.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.rksp.Semenyako.entity.EventAggregate;

import java.sql.*;

@Service
public class ClickHouseService {
    
    @Value("${clickhouse.url}")
    private String clickhouseUrl;
    
    @Value("${clickhouse.username:default}")
    private String username;
    
    @Value("${clickhouse.password:}")
    private String password;
    
    public void saveEventAggregate(EventAggregate aggregate) {
        String sql = "INSERT INTO processor_db.агрегаты_событий_студентов (дата_и_время_записи, количество_записей) VALUES (?, ?)";
        
        try (Connection connection = DriverManager.getConnection(clickhouseUrl, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            // ClickHouse requires Timestamp for DateTime type
            java.sql.Timestamp timestamp = java.sql.Timestamp.valueOf(aggregate.getRecordDateAndTime());
            statement.setTimestamp(1, timestamp);
            statement.setLong(2, aggregate.getRecordCount());
            statement.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error saving event aggregate to ClickHouse", e);
        }
    }
}
