package com.library.management.controller;

import com.library.management.dto.UserResponse;
import com.library.management.mapper.UserMapper;
import com.library.management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    // Get all mock users
    @GetMapping
    public List<UserResponse> getAllUsers() {

        return userService.getAllUsers()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }
}