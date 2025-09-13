package com.studentapp.todoapp.config;

import com.studentapp.todoapp.model.User;
import com.studentapp.todoapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if admin already exists
            if (userRepository.findByEmail("kabita@gmail.com") == null) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("kabita@gmail.com");
                admin.setPassword(passwordEncoder.encode("pw12345"));
                admin.setRole("ROLE_ADMIN");
                admin.setCourse("Admin Course");
                admin.setSemester("Admin Semester");
                admin.setPhoneNumber("1234567890");
                admin.setGender("Female");

                userRepository.save(admin);

                System.out.println("Default admin user created");
            } else {
                System.out.println("Admin user already exists");
            }
        };
    }
}
