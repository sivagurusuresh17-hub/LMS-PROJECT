package com.example.coursedash.service.impl;

import com.example.coursedash.model.User;
import com.example.coursedash.model.Role;
import com.example.coursedash.repository.UserRepository;
import com.example.coursedash.service.AdminService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;

    public AdminServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User changeUserRole(UUID id, String newRole) {
        User u = getUserById(id);
        u.setRole(Role.valueOf(newRole));
        return userRepository.save(u);
    }
}
