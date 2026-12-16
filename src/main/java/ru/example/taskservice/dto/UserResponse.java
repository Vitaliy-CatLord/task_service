package ru.example.taskservice.dto;

import ru.example.taskservice.model.User;

public record UserResponse(Long id, String name, String email) {
    public static UserResponse fromUser(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getEmail());
    }
}
