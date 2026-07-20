package com.example.taskmanagement.services.impl;

import com.example.taskmanagement.models.User;
import com.example.taskmanagement.repositories.UserRepository;
import com.example.taskmanagement.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User findUserById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User createUser(User user) {
        userRepository.save(user);
        return user;
    }

    @Override
    public User updateUser(int id, User user) {
        return userRepository.update(id, user);
    }

    @Override
    public User deleteUserById(int id) {
        return userRepository.deleteById(id);
    }
}
