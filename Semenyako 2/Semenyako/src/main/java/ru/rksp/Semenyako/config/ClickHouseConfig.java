package ru.rksp.Semenyako.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Component
public class ClickHouseConfig implements CommandLineRunner {
    
    @Value("${clickhouse.url}")
    private String clickhouseUrl;
    
    @Value("${clickhouse.username:default}")
    private String username;
    
    @Value("${clickhouse.password:}")
    private String password;
    
    @Override
    public void run(String... args) throws Exception {
        createTableIfNotExists();
    }
    
    private void createTableIfNotExists() {
        // First, ensure database exists
        String createDbSql = "CREATE DATABASE IF NOT EXISTS processor_db";
        String sql = "CREATE TABLE IF NOT EXISTS processor_db.агрегаты_событий_студентов (" +
                     "дата_и_время_записи DateTime NOT NULL, " +
                     "количество_записей UInt64 NOT NULL" +
                     ") ENGINE = MergeTree() " +
                     "ORDER BY дата_и_время_записи";
        
        try {
            // Connect to default database first
            String defaultUrl = clickhouseUrl.replace("/processor_db", "/default");
            try (Connection connection = DriverManager.getConnection(defaultUrl, username, password);
                 Statement statement = connection.createStatement()) {
                statement.execute(createDbSql);
            }
            
            // Now create table in processor_db
            try (Connection connection = DriverManager.getConnection(clickhouseUrl, username, password);
                 Statement statement = connection.createStatement()) {
                statement.execute(sql);
                System.out.println("ClickHouse table 'агрегаты_событий_студентов' created or already exists");
            }
            
        } catch (Exception e) {
            System.err.println("Error creating ClickHouse table: " + e.getMessage());
            // Don't throw exception to allow application to start even if ClickHouse is not ready
        }
    }
}
