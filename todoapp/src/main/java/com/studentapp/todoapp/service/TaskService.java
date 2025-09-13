package com.studentapp.todoapp.service;

import com.studentapp.todoapp.model.Task;
import com.studentapp.todoapp.model.User;

import java.util.List;

public interface TaskService {
    List<Task> findTasksByUser(User user);
    Task findById(Long id);
    void save(Task task);
    void delete(Task task);
}















