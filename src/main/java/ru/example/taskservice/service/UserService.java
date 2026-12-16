package ru.example.taskservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.example.taskservice.dto.UserCreateRequest;
import ru.example.taskservice.dto.UserResponse;
import ru.example.taskservice.model.User;
import ru.example.taskservice.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public UserResponse create(UserCreateRequest request) {
        User user = userRepository.save(new User(request.getName(), request.getEmail()));
        return UserResponse.fromUser(user);
    }

    public List<UserResponse> getList() {
        return userRepository.findAll().stream().map(UserResponse::fromUser).toList();
    }
}
