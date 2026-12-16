package ru.example.taskservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.taskservice.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
