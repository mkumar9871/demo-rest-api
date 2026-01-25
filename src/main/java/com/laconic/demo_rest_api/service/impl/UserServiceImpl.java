package com.laconic.demo_rest_api.service.impl;

import com.laconic.demo_rest_api.entity.User;
import com.laconic.demo_rest_api.jpa.UserRepository;
import com.laconic.demo_rest_api.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    @Override
    public User getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user;
    }
}
