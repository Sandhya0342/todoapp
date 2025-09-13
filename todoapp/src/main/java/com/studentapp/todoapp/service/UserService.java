package com.studentapp.todoapp.service;

import com.studentapp.todoapp.dto.UserDto;
import com.studentapp.todoapp.model.User;

import java.util.List;

public interface UserService {

    User saveUser(UserDto userDto);

    User findByEmail(String email);

    List<User> getAllUsers();

    void deleteUserById(Long id);

    List<User> searchUsersByEmail(String email);
}
