package com.example.todolist.controllers;

import com.example.todolist.models.Task;
import com.example.todolist.services.TaskService;
import com.example.todolist.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;
    private final UserService userService;
    @Autowired
    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        return ResponseEntity.ok(taskService.findAllTasks());
    }
//    @GetMapping("/{id}")
//    public ResponseEntity<Task> getTaskById(@PathVariable int id){
//        return taskService.findAllTasks()
//                .stream()
//                .filter(task -> task.getId() == id)
//                .findFirst()
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//
//    }
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchTasks(@RequestParam String title){
        return ResponseEntity.ok(taskService.findAllTasks().stream().filter(task -> task.getTitle().equals(title)).toList());
    }
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task){
        try{
            Task newTask = taskService.addTask(task);
            return ResponseEntity.status(201).body(newTask);
        } catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PutMapping("{id}")
    public ResponseEntity<?> updateTask(@PathVariable int id, @RequestBody Task task){
        Task updated = taskService.updateTask(id, task);
        if(updated != null){
            return ResponseEntity.ok(updated);

        }else{
            return  ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    public  ResponseEntity<?> deleteTask(@PathVariable int id){
        Task deleted = taskService.deleteTask(id);
        if(deleted != null ){
            return ResponseEntity.noContent().build();
        }else{
            return  ResponseEntity.notFound().build();

        }
    }
}
