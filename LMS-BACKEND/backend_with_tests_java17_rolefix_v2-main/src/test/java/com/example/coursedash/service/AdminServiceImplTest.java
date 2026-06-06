package com.example.coursedash.service;

import com.example.coursedash.model.User;
import com.example.coursedash.repository.UserRepository;
import com.example.coursedash.service.impl.AdminServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AdminServiceImpl adminService;

    @Test
    void listAllUsers_returnsAll() {
        User u1 = new User(); u1.setEmail("a@example.com");
        User u2 = new User(); u2.setEmail("b@example.com");
        when(userRepository.findAll()).thenReturn(List.of(u1, u2));

        java.util.List<com.example.coursedash.model.User> res = adminService.listAllUsers();
        assertEquals(2, res.size());
        verify(userRepository).findAll();
    }

    @Test
    void changeUserRole_updatesRole() {
        UUID id = UUID.randomUUID();
        User u = new User();
        u.setId(id);
        u.setRole(com.example.coursedash.model.Role.valueOf("ROLE_STUDENT"));
        when(userRepository.findById(id)).thenReturn(Optional.of(u));
        when(userRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        com.example.coursedash.model.User updated = adminService.changeUserRole(id, "ROLE_INSTRUCTOR");
        assertEquals("ROLE_INSTRUCTOR", updated.getRole());
        verify(userRepository).save(u);
    }
}
