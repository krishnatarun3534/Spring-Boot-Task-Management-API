package com.example.studentSB.service.serviceInterfaces;

import com.example.studentSB.data.User;

import java.util.List;

public interface UsersService {
    User createUser(User user);
    User getUserById(Long userId);
    List<User> getAllUser();
}
