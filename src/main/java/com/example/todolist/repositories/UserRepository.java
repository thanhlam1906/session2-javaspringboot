package com.example.todolist.repositories;

import com.example.todolist.models.Role;
import com.example.todolist.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepository {
    private List<User> users = new ArrayList<>();
    public UserRepository(){
        users.add(new User(1, "lam", "lam@example.com", Role.Admin));
        users.add(new User(2, "hoa", "hoa@example.com", Role.User));
        users.add(new User(3, "minh", "minh@example.com", Role.User));
    }
    public List<User> findAll() {
        return users;
    }

    public User findById(int id){
        return users.stream().filter(user -> user.getId() == id).findFirst().orElse(null);
    }
}
