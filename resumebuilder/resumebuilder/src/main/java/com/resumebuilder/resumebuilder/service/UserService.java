package com.resumebuilder.resumebuilder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumebuilder.resumebuilder.entity.User;
import com.resumebuilder.resumebuilder.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public User getLatestUser() {
        return userRepository.findTopByOrderByIdDesc();
    }
}