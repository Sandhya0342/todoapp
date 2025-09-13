package com.studentapp.todoapp.repository;

import com.studentapp.todoapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    // Find users with emails containing the search string (case-insensitive)
    List<User> findByEmailContainingIgnoreCase(String email);
}







