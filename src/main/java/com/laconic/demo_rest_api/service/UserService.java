package com.laconic.demo_rest_api.service;

import com.laconic.demo_rest_api.dto.UserDto;
import com.laconic.demo_rest_api.entity.User;

import java.util.List;

public interface UserService {
    User getUserById(Long id);
    List<User> getAllUsers();
    User createUser(UserDto userDto);
    User updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
}