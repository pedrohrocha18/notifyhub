package com.notifyhub.auth_service.controller;

import com.notifyhub.auth_service.dto.CreateUserRequestDto;
import com.notifyhub.auth_service.dto.UserResponseDto;
import com.notifyhub.auth_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/create")
    public UserResponseDto create(@Valid @RequestBody CreateUserRequestDto request) {
        return userService.create(request);
    }
}
