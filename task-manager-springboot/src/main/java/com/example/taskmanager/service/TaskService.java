package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskCreateRequest;
import com.example.taskmanager.dto.TaskUpdateRequest;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.mapper.TaskMapper;
import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class TaskService {
    private final TaskMapper mapper;

    public TaskService(TaskMapper mapper) {
        this.mapper = mapper;
    }

    public List<Task> list() {
        return mapper.findAll();
    }

    public Task get(Long id) {
        return mapper.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task " + id + " not found"));
    }

    public Task create(TaskCreateRequest req) {
        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setStatus(StringUtils.hasText(req.getStatus()) ? req.getStatus() : "PENDING");
        t.setUserId(req.getUserId());
        mapper.insert(t);
        return t;
    }

    public Task update(Long id, TaskUpdateRequest req) {
        Task current = get(id);
        if (StringUtils.hasText(req.getTitle())) current.setTitle(req.getTitle());
        if (req.getDescription() != null) current.setDescription(req.getDescription());
        if (StringUtils.hasText(req.getStatus())) current.setStatus(req.getStatus());
        if (req.getUserId() != null) current.setUserId(req.getUserId());
        mapper.update(current);
        return get(id);
    }

    public void delete(Long id) {
        get(id); // ensure exists
        mapper.delete(id);
    }
}
