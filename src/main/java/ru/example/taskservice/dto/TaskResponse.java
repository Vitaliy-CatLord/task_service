package ru.example.taskservice.dto;

import ru.example.taskservice.model.Task;

import java.time.Instant;

public record TaskResponse(
        Long id,
        String name,
        Long agentId,
        String agentName,
        String description,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
    public static TaskResponse fromTask(Task t) {
        return new TaskResponse(
                t.getId(),
                t.getName(),
                t.getAgent() == null ? null : t.getAgent().getId(),
                t.getAgent() == null ? null : t.getAgent().getName(),
                t.getDescription(),
                t.getStatus().name(),
                t.getCreatedAt(),
                t.getUpdatedAt()
        );
    }
}
