package com.example.coursedash.controller;

import com.example.coursedash.dto.LoginRequest;
import com.example.coursedash.dto.SignupRequest;
import com.example.coursedash.model.Role;
import com.example.coursedash.model.User;
import com.example.coursedash.repository.UserRepository;
import com.example.coursedash.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        Optional<User> exists = userRepo.findByEmail(req.getEmail());
        if (exists.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message","Email already exists"));
        }
        User u = new User();
        u.setEmail(req.getEmail());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setFullName(req.getFullName());
        try {
            u.setRole(Role.valueOf("ROLE_" + req.getRole().toUpperCase()));
        } catch(Exception ex) {
            u.setRole(Role.ROLE_STUDENT);
        }
        userRepo.save(u);
        String token = jwtUtil.generateToken(u.getId(), u.getRole().name(), u.getEmail());
        return ResponseEntity.ok(Map.of("token", token, "user", Map.of("id", u.getId(), "email", u.getEmail(), "role", u.getRole())));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Optional<User> opt = userRepo.findByEmail(req.getEmail());
        if (opt.isEmpty() || !passwordEncoder.matches(req.getPassword(), opt.get().getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Invalid credentials"));
        }
        User u = opt.get();
        String token = jwtUtil.generateToken(u.getId(), u.getRole().name(), u.getEmail());
        return ResponseEntity.ok(Map.of("token", token, "user", Map.of("id", u.getId(), "email", u.getEmail(), "role", u.getRole())));
    }
public ResponseEntity<?> registerUser(@RequestBody SignupRequest signupRequest) {
    // Delegate to existing signup method if present
    return signup(signupRequest);
}
public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
    // Delegate to existing login method if present
    return login(loginRequest);
}

}