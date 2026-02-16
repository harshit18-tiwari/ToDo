package com.example.todo.service;

import com.example.todo.dto.*;
import com.example.todo.model.*;
import com.example.todo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final ToDoRepo toDoRepo;
    private final UserRepo userRepo;

    public ToDoResponseDto create(ToDoRequestDto dto, String username) {

        UserModel user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ToDoModel todo = new ToDoModel();

        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setUserId(user.getId());

        ToDoModel saved = toDoRepo.save(todo);

        return new ToDoResponseDto(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.isCompleted()
        );
    }

    public List<ToDoResponseDto> getAll(String username) {

        UserModel user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return toDoRepo.findByUserId(user.getId())
                .stream()
                .map(todo -> new ToDoResponseDto(
                        todo.getId(),
                        todo.getTitle(),
                        todo.getDescription(),
                        todo.isCompleted()
                ))
                .collect(Collectors.toList());
    }
}
