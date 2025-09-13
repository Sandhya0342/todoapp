package com.studentapp.todoapp.controller;

import com.studentapp.todoapp.model.Task;
import com.studentapp.todoapp.model.User;
import com.studentapp.todoapp.service.TaskService;
import com.studentapp.todoapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/user")
public class TaskController {

    @Autowired
    private UserService userService;

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String userTasks(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        model.addAttribute("tasks", taskService.findTasksByUser(user));
        model.addAttribute("user", user);
        return "user/tasklist";
    }

    @PostMapping("/addTask")
    public String addTask(@ModelAttribute("newTask") Task task, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);

        if (user == null || user.getId() == null) {
            // Optional: log this or show a friendly message instead
            throw new RuntimeException("Authenticated user not found or not saved in database.");
        }

        task.setUser(user);
        task.setCreatedDate(LocalDate.now());
        task.setCompleted(false);
        taskService.save(task);

        return "redirect:/user/dashboard";
    }

    @GetMapping("/editTask/{id}")
    public String showEditTaskForm(@PathVariable Long id, Model model) {
        Task task = taskService.findById(id);
        model.addAttribute("task", task);
        return "user/edittask";
    }

    @PostMapping("/editTask/{id}")
    public String updateTask(@PathVariable Long id, @ModelAttribute("task") Task task) {
        Task existingTask = taskService.findById(id);
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setPriority(task.getPriority());
        existingTask.setDeadline(task.getDeadline());
        existingTask.setCompleted(task.isCompleted());
        taskService.save(existingTask);
        return "redirect:/user/dashboard";
    }

    @GetMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable Long id) {
        Task task = taskService.findById(id);
        if (task != null) {
            taskService.delete(task);
        }
        return "redirect:/user/dashboard";
    }

    @PostMapping("/toggleTaskStatus/{id}")
    public String toggleTaskStatus(@PathVariable Long id) {
        Task task = taskService.findById(id);
        if (task != null) {
            task.setCompleted(!task.isCompleted());
            taskService.save(task);
        }
        return "redirect:/user/dashboard";
    }
}
