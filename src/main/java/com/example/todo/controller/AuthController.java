package com.example.todo.controller;

import com.example.todo.dto.RegisterRequestDto;
import com.example.todo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDto dto) {

        authService.register(dto);

        return "User Registered Successfully";
    }
}
