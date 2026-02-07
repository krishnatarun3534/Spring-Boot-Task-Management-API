package com.example.studentSB.service;

import com.example.studentSB.Repository.UserRepository;
import com.example.studentSB.data.User;
import com.example.studentSB.service.serviceInterfaces.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UsersService {
    private final UserRepository userRepository;
    public User createUser(User user){
        return userRepository.save(user);
    }
    public User getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow();
    }
    public List<User> getAllUser(){
        return userRepository.findAll();
    }
}
