package com.example.todo.controller;

import com.example.todo.dto.*;
import com.example.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")


@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class ToDoController {

    private final TodoService todoService;

    @PostMapping
    public ToDoResponseDto create(
            @RequestBody ToDoRequestDto dto,
            Authentication authentication
    ) {

        return todoService.create(dto, authentication.getName());
    }

    @GetMapping
    public List<ToDoResponseDto> getAll(Authentication authentication) {

        return todoService.getAll(authentication.getName());
    }
}
