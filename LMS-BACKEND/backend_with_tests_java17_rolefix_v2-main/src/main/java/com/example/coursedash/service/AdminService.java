package com.example.coursedash.service;

import com.example.coursedash.model.User;
import java.util.List;
import java.util.UUID;

public interface AdminService {
    List<User> listAllUsers();
    User getUserById(UUID id);
    User changeUserRole(UUID id, String newRole);
}
