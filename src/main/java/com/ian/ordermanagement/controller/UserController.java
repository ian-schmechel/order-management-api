package com.ian.ordermanagement.controller;

import com.ian.ordermanagement.dto.UserRequestDTO;
import com.ian.ordermanagement.dto.UserResponseDTO;
import com.ian.ordermanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDTO createUser(@RequestBody @Valid UserRequestDTO dto) {
        return userService.createUser(dto);
    }
}