package com.example.todolist.controllers;

import com.example.todolist.models.User;
import com.example.todolist.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.ok(userService.findAllUser());
    }
    @GetMapping("/search")
    public  ResponseEntity<List<User>> searchByName(@RequestParam String name){
        return ResponseEntity.ok(userService.findAllUser().stream().filter(user -> user.getUsername().equals(name)).toList());
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> searchById(@PathVariable int id){
        User user = userService.findById(id);
        if(userService == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
}
