package dev.yashshekhar.expensetrackerbackend.controller;

import dev.yashshekhar.expensetrackerbackend.model.User;
import dev.yashshekhar.expensetrackerbackend.repository.UserRepository;
import dev.yashshekhar.expensetrackerbackend.request.AuthLoginRequest;
import dev.yashshekhar.expensetrackerbackend.request.AuthRegisterRequest;
import dev.yashshekhar.expensetrackerbackend.request.SuccessResponse;
import dev.yashshekhar.expensetrackerbackend.response.AuthResponse;
import dev.yashshekhar.expensetrackerbackend.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import static dev.yashshekhar.expensetrackerbackend.util.ResponseUtil.successResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository repo, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse> register(@RequestBody AuthRegisterRequest request) {
        if (repo.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(successResponse("error", List.of("User already exists")));
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        repo.save(user);
        return ResponseEntity.ok(successResponse("success", List.of("User registered successfully")));
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthLoginRequest request) {
        Optional<User> user = repo.findByEmail(request.getEmail());

        if (user.isEmpty() || !passwordEncoder.matches(request.getPassword(), user.get().getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.get().getEmail());
        return new AuthResponse(token);
    }
}
