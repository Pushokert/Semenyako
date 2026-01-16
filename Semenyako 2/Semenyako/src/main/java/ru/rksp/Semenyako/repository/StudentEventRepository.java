package ru.rksp.Semenyako.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rksp.Semenyako.entity.StudentEvent;

@Repository
public interface StudentEventRepository extends JpaRepository<StudentEvent, Long> {
    long count();
}
