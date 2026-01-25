package com.laconic.demo_rest_api.service;

import com.laconic.demo_rest_api.entity.User;

public interface UserService {
    User getUserById(Long id);
}
