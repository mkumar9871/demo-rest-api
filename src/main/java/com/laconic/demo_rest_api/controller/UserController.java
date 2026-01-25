package com.laconic.demo_rest_api.controller;

import com.laconic.demo_rest_api.dto.UserDto;
import com.laconic.demo_rest_api.entity.User;
import com.laconic.demo_rest_api.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable("id") Long id) {
        User user = userService.getUserById(id);
        return new UserDto(user);
    }
}
