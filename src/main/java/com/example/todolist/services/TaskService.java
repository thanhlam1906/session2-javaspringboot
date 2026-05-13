package com.example.todolist.services;

import com.example.todolist.models.Task;
import com.example.todolist.models.User;
import com.example.todolist.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;
    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService){
        this.userService = userService;
        this.taskRepository = taskRepository;
    }

    public List<Task> findAllTasks(){
        return taskRepository.findAll();
    }
    public Task addTask(Task task){
        User assignUser = userService.findById(task.getAssignTo());
        if (assignUser == null){
            throw new IllegalArgumentException("user khong ton tai");
        }

        List<Task> tasks = new ArrayList<>(taskRepository.findAll());
        tasks.add(task);
        return task;
    }
    public Task updateTask(int id, Task task){
        return  taskRepository.save(id, task);
    }
    public  Task deleteTask(int id){
        return  taskRepository.delete(id);
    }
}
