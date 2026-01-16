-- ClickHouse initialization script
-- Table: агрегаты_событий_студентов

CREATE TABLE IF NOT EXISTS агрегаты_событий_студентов (
    дата_и_время_записи DateTime NOT NULL,
    количество_записей UInt64 NOT NULL
) ENGINE = MergeTree()
ORDER BY дата_и_время_записи;
