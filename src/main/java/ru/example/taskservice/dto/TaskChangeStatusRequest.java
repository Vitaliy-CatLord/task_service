package ru.example.taskservice.dto;

import jakarta.validation.constraints.NotNull;
import ru.example.taskservice.model.TaskStatus;

public record TaskChangeStatusRequest(@NotNull TaskStatus taskStatus) {
}
