package com.example.demo;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    TaskRepository repository;

  public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> findAllTasks() {
        return repository.findAll();
    }
    public Task findTaskById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
    }

    @Transactional
    public Task createTask(Task task) {
        task.setId(null);
        if(task.getStatus() == null) {
            task.setStatus(Status.PENDING);
        }
        if(task.getPriority() == null) {
            task.setPriority(Priority.HIGH);
        }
        Task saved = repository.save(task);
        return saved;
    }
    @Transactional
    public Task updateTask(Long id, Task task) {
        Task existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setPriority(task.getPriority());
        existing.setStatus(task.getStatus());
        Task updated = repository.save(existing);
        return updated;
    }
    public boolean deleteTask(Long id) {

     Task existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        repository.delete(existing);

        return false;
    }
    public Task markDone(Long id) {
        Task existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        existing.setStatus(Status.COMPLETED);
        repository.save(existing);
        return existing;
    }


}
