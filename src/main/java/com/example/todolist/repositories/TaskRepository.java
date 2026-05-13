package com.example.todolist.repositories;

import com.example.todolist.models.Priority;
import com.example.todolist.models.Task;
import com.example.todolist.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TaskRepository {
    private List<Task> tasks =  new ArrayList<>();
    public TaskRepository(){
        tasks.add(new Task(1, "Học Spring Boot", "Làm bài tập cơ bản", Priority.High, 1));
        tasks.add(new Task(2, "Viết báo cáo", "Hoàn thành báo cáo tuần", Priority.Moderate, 2));
        tasks.add(new Task(3, "Fix bug", "Sửa lỗi đăng nhập", Priority.High, 1));
        tasks.add(new Task(4, "Thiết kế API", "Viết design.md cho endpoints", Priority.High, 3));
        tasks.add(new Task(5, "Code UI", "Xây dựng giao diện React", Priority.Low, 2));
        tasks.add(new Task(6, "Test chức năng", "Viết test case cho module", Priority.Moderate, 2));
        tasks.add(new Task(7, "Triển khai server", "Deploy lên Heroku", Priority.High, 1));
        tasks.add(new Task(8, "Viết tài liệu", "Document cho project", Priority.Low, 3));
        tasks.add(new Task(9, "Học Docker", "Thử nghiệm container hóa", Priority.Moderate, 2));
        tasks.add(new Task(10, "Review code", "Kiểm tra pull request", Priority.High, 3));
    }
    public List<Task>  findAll(){
        return tasks;
    }
    public Task findById(int id){
        return tasks.stream().filter(task -> task.getId() == id).findFirst().orElse(null);
    }

    public Task save(int id, Task updatedTask) {
        Task existing = findById(id);
        if (existing != null) {
            existing.setTitle(updatedTask.getTitle());
            existing.setDescription(updatedTask.getDescription());
            existing.setPriority(updatedTask.getPriority());
            existing.setAssignTo(updatedTask.getAssignTo());
            return existing;
        }
        return null;
    }

    public Task delete(int id){
        Task existing = findById(id);
        if (existing != null){
            tasks.remove(existing);
            return existing;
        }
        return null;
    }

}
