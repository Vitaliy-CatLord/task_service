package ru.example.taskservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.example.taskservice.dto.PageResponse;
import ru.example.taskservice.dto.TaskChangeStatusRequest;
import ru.example.taskservice.dto.TaskCreateRequest;
import ru.example.taskservice.dto.TaskResponse;
import ru.example.taskservice.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskCreateRequest request) {
        return taskService.create(request);
    }

    @GetMapping("/{id}")
    public TaskResponse getById(@PathVariable Long id) {
        return taskService.getById(id);
    }

    // GET /api/tasks?page=0&size=20&sort=id,asc
    @GetMapping
    public PageResponse<TaskResponse> getPage(@PageableDefault(size = 20) Pageable pageable) {
        return taskService.getList(pageable);
    }

    @PostMapping("/{taskId}/assing/{agentId}")
    public TaskResponse assignAgent(@PathVariable Long taskId, @PathVariable Long agentId) {
        return taskService.assignAgent(taskId, agentId);
    }

    @PatchMapping("/{id}/status")
    public TaskResponse changeStatus(@PathVariable Long id, @Valid@RequestBody TaskChangeStatusRequest request) {
        return taskService.changeStatus(id, request.taskStatus());
    }

}
