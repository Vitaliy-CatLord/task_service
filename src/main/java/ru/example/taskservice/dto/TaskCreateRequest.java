package ru.example.taskservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskCreateRequest {
    @NotBlank(message = "Название должно быть заполнено")
    @Size(max = 250, message = "Название должно быть до 250 символов")
    String name;

    @NotBlank(message = "Описание должно быть заполнено")
    @Size(max = 10000, message = "Описание должно быть до 10000 символов")
    String description;

}
