package ru.example.taskservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.taskservice.dto.PageResponse;
import ru.example.taskservice.dto.TaskCreateRequest;
import ru.example.taskservice.dto.TaskResponse;
import ru.example.taskservice.errorHandler.NotFoundException;
import ru.example.taskservice.kafkaEvent.TaskEvent;
import ru.example.taskservice.model.Task;
import ru.example.taskservice.model.TaskStatus;
import ru.example.taskservice.model.User;
import ru.example.taskservice.repository.TaskRepository;
import ru.example.taskservice.repository.UserRepository;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public TaskResponse create(TaskCreateRequest request) {
        Task task = taskRepository.save(new Task(request.getName(), request.getDescription()));
        eventPublisher.publishEvent(TaskEvent.created(task.getId()));
        return TaskResponse.fromTask(task);

    }

    public TaskResponse getById(Long id) {
        return TaskResponse.fromTask(getOrThrow(id));
    }

    public PageResponse<TaskResponse> getList(Pageable pageable) {
        Sort sort = pageable.getSort().isUnsorted()
                ? Sort.by("id")
                : pageable.getSort();
        Pageable effective = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
        Page<TaskResponse> page = taskRepository.findAll(effective).map(TaskResponse::fromTask);
        return PageResponse.of(page);
    }

    @Transactional
    public TaskResponse assignAgent(Long taskId, Long agentId) {
        Task task = getOrThrow(taskId);
        User user = userRepository.findById(agentId)
                .orElseThrow(() -> new NotFoundException("User " + agentId + " not found"));
        task.assignTo(user);
        eventPublisher.publishEvent(TaskEvent.assigned(task.getId(), user.getId()));
        return TaskResponse.fromTask(task);
    }

    @Transactional
    public TaskResponse changeStatus(Long taskId, TaskStatus taskStatus) {
        Task task = getOrThrow(taskId);
        task.setStatus(taskStatus);
        return TaskResponse.fromTask(task);
    }



    private Task getOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task " + id + " not found"));
    }
}
