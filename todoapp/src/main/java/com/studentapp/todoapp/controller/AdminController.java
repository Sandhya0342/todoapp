package com.studentapp.todoapp.controller;

import com.studentapp.todoapp.model.User;
import com.studentapp.todoapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String showAdminDashboard(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin/admindashboard";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/search")
    public String searchUser(@RequestParam("email") String email, Model model) {
        List<User> users = userService.searchUsersByEmail(email);
        model.addAttribute("users", users);
        return "admin/admindashboard";
    }
}
