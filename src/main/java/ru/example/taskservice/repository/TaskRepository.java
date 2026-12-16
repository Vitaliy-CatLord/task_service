package ru.example.taskservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.taskservice.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
