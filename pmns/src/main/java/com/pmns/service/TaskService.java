package com.pmns.service;
import com.pmns.Entity.TaskEntity;
import com.pmns.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskEntity save(TaskEntity task) {
        return repository.save(task);
    }

    public List<TaskEntity> getAll() {
        return repository.findAll();
    }

    public TaskEntity getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<TaskEntity> getEventsBetween(LocalDateTime start, LocalDateTime end) {
        return repository.findByStartDateTimeBetween(start, end);
    }
}
