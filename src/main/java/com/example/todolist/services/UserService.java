package com.example.todolist.services;

import com.example.todolist.models.User;
import com.example.todolist.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<User> findAllUser(){
        return userRepository.findAll();
    }
    public User findById(int id){
        return userRepository.findById(id);
    }
}
