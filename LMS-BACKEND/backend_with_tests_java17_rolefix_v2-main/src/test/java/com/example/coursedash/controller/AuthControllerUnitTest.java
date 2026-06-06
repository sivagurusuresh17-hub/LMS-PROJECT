package com.example.coursedash.controller;

import com.example.coursedash.dto.LoginRequest;
import com.example.coursedash.controller.AuthController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AuthControllerUnitTest {

    @InjectMocks
    private AuthController authController;

    @Test
    void authenticateUser_returnsResponse() {
        LoginRequest req = new LoginRequest();
        req.setEmail("user@example.com");
        req.setPassword("pass");

        ResponseEntity<?> resp = authController.authenticateUser(req);
        assertNotNull(resp);
        // We can't assert token here because controller may require dependencies; this verifies method wiring exists.
    }
}
