package org.example.bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bt2.dto.CreateUserRequest;
import org.example.bt2.entity.User;
import org.example.bt2.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }
}
