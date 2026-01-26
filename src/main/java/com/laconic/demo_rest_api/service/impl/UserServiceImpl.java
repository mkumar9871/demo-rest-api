package com.laconic.demo_rest_api.service.impl;

import com.laconic.demo_rest_api.dto.UserDto;
import com.laconic.demo_rest_api.entity.User;
import com.laconic.demo_rest_api.jpa.UserRepository;
import com.laconic.demo_rest_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User createUser(UserDto userDto) {
        User user = User.builder()
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .passwordHash(userDto.getPasswordHash())
                .active(userDto.getActive() != null ? userDto.getActive() : true)
                .build();
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, UserDto userDto) {
        User user = getUserById(id);
        
        if (userDto.getUsername() != null) user.setUsername(userDto.getUsername());
        if (userDto.getEmail() != null) user.setEmail(userDto.getEmail());
        if (userDto.getPasswordHash() != null) user.setPasswordHash(userDto.getPasswordHash());
        if (userDto.getActive() != null) user.setActive(userDto.getActive());
        
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}