package ru.example.taskservice.kafkaEvent;

import java.time.Instant;

public record TaskEvent(
        String eventType,
        Long taskId,
        Long agentId,
        Instant occurredAt
) {
    public static TaskEvent created(Long taskId) {
        return new TaskEvent(TaskEventType.TASK_CREATED.name(), taskId, null, Instant.now());
    }

    public static TaskEvent assigned(Long taskId, Long agentId) {
        return new TaskEvent(TaskEventType.TASK_ASSIGNED.name(), taskId, agentId, Instant.now());
    }

}
