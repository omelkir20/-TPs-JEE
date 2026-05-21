package com.example.user.service;

import com.example.user.dto.UserDto;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) { this.repository = repository; }

    public List<UserDto> getAllUsers() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public Optional<UserDto> getUserById(Integer id) {
        return repository.findById(id).map(this::toDto);
    }

    public UserDto createUser(User user) {
        if (repository.existsByUsername(user.getUsername()))
            throw new RuntimeException("Username already exists");
        if (repository.existsByEmail(user.getEmail()))
            throw new RuntimeException("Email already exists");
        return toDto(repository.save(user));
    }

    public UserDto updateUser(Integer id, User details) {
        User user = repository.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));
        user.setUsername(details.getUsername());
        user.setEmail(details.getEmail());
        if (details.getPassword() != null) user.setPassword(details.getPassword());
        return toDto(repository.save(user));
    }

    public void deleteUser(Integer id) {
        repository.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));
        repository.deleteById(id);
    }

    private UserDto toDto(User u) { return new UserDto(u.getId(), u.getUsername(), u.getEmail()); }
}
