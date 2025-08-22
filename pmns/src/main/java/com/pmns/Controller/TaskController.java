package com.pmns.Controller;
import com.pmns.Entity.TaskEntity;
import com.pmns.service.TaskService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    
    @PostMapping
    public TaskEntity create(@RequestBody TaskEntity task) {
        return service.save(task);
    }

   
    @GetMapping
    public List<TaskEntity> getAll() {
        return service.getAll();
    }

   
    @GetMapping("/{id}")
    public TaskEntity getById(@PathVariable Long id) {
        return service.getById(id);
    }

    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Task deleted successfully";
    }

   
    @GetMapping("/range")
    public List<TaskEntity> getEventsInRange(
            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) 
    {
        return service.getEventsBetween(start, end);
    }
}



