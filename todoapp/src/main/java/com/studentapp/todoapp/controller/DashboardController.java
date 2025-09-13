package com.studentapp.todoapp.controller;

import com.studentapp.todoapp.model.Task;
import com.studentapp.todoapp.model.User;
import com.studentapp.todoapp.service.TaskService;
import com.studentapp.todoapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/user")
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")  // Single handler for /user/dashboard
    public String userDashboard(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);

        List<Task> tasks = taskService.findTasksByUser(user);

        // Count pending tasks
        long pendingCount = tasks.stream()
                .filter(task -> !task.isCompleted())
                .count();

        // Count tasks due today (pending)
        long dueTodayCount = tasks.stream()
                .filter(task -> !task.isCompleted()
                        && task.getDeadline() != null
                        && task.getDeadline().isEqual(LocalDate.now()))
                .count();

        model.addAttribute("tasks", tasks);
        model.addAttribute("user", user);
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("newTask", new Task());

        // Add your notification counts
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("dueTodayCount", dueTodayCount);

        return "user/userdashboard";  // Your Thymeleaf template
    }
}
