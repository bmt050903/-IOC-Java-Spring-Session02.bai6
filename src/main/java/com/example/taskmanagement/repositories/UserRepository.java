package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1, "nguyenvana", "a@gmail.com", "ADMIN"));
        users.add(new User(2, "nguyenvanb", "b@gmail.com", "USER"));
        users.add(new User(3, "nguyenvanc", "c@gmail.com", "USER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(Integer id) {
       for (User user : users) {
           if (user.getId() == id) {
               return user;
           }
       }
       return null;
    }

    public void save(User user) {
        users.add(user);
    }

    public User update(int id, User newUser) {

        User oldUser = findById(id);

        if (oldUser == null) {
            return null;
        }

        oldUser.setUsername(newUser.getUsername());
        oldUser.setEmail(newUser.getEmail());
        oldUser.setRole(newUser.getRole());

        return oldUser;
    }
    public User deleteById(int id) {

        User user = findById(id);

        if (user == null) {
            return null;
        }

        users.remove(user);

        return user;
    }

}
