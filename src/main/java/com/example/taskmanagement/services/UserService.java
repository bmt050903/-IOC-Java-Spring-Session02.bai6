package com.example.taskmanagement.services;

import com.example.taskmanagement.models.User;

import java.util.List;

public interface  UserService {

    List<User> findAllUsers();

    User findUserById(Integer id);

    User createUser(User user);

    User updateUser(int id, User user);

    User deleteUserById(int id);

}
