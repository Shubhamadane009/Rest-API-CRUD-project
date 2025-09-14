package com.restAPI.restAPI.Controller;

import com.restAPI.restAPI.Model.Task;
import com.restAPI.restAPI.Services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService services;

    public TaskController(TaskService services)
    {
        this.services=services;
    }

    @GetMapping
    public List<Task> getTasks()
    {
        return services.getAllTasks();
    }

    @PostMapping
    public Task addTask(@RequestBody Task task)
    {
        return services.AddTask(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
         services.deleteTaskById(id);
    }
    @GetMapping("/{id}")
    public Task fetchTask(@PathVariable Long id)
    {
        return services.findTask(id);
    }
    @PutMapping("/{id}")
    public Task GetTask(@PathVariable Long id, @RequestBody Task updatetask)
    {
        Task task = services.findTask(id);
        task.setTitle(updatetask.getTitle());
        task.setCompleted(updatetask.isCompleted());
        return services.save(task);

    }

}
