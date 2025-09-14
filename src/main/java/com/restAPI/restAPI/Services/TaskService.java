package com.restAPI.restAPI.Services;

import com.restAPI.restAPI.Model.Task;
import com.restAPI.restAPI.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository)
    {
        this.repository=repository;
    }
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task AddTask(Task task) {
        return repository.save(task);
    }

    public void deleteTaskById(Long id) {
        repository.deleteById(id);
    }

    public Task findTask(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Task save(Task task) {
        return repository.save(task);
    }
}
