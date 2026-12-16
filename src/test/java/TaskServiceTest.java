import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import ru.example.taskservice.errorHandler.NotFoundException;
import ru.example.taskservice.kafkaEvent.TaskEvent;
import ru.example.taskservice.model.Task;
import ru.example.taskservice.model.User;
import ru.example.taskservice.repository.TaskRepository;
import ru.example.taskservice.repository.UserRepository;
import ru.example.taskservice.service.TaskService;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository taskRepository;
    @Mock
    UserRepository userRepository;
    @Mock
    ApplicationEventPublisher eventPublisher;

    @InjectMocks
    TaskService taskService;

    @Test
    void assignExecutor_assignsAndPublishesEvent() {
        Task task = new Task("Fix bug", "desc");
        User user = new User("Alice", "alice@example.com");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(userRepository.findById(2L)).thenReturn(Optional.of(user));

        taskService.assignAgent(1L, 2L);

        assertThat(task.getAgent()).isEqualTo(user);

        ArgumentCaptor<TaskEvent> captor = ArgumentCaptor.forClass(TaskEvent.class);
        verify(eventPublisher).publishEvent(captor.capture());

        TaskEvent event = captor.getValue();
        assertThat(event.eventType()).isEqualTo("TASK_ASSIGNED");
    }

    @Test
    void assignExecutor_unknownTask_throws404() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.assignAgent(99L, 2L))
                .isInstanceOf(NotFoundException.class);
        verifyNoInteractions(eventPublisher); // событие не ушло — хорошо
    }
}

