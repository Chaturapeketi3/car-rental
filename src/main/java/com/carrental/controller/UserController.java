package com.carrental.controller;

import com.carrental.dto.RegisterRequest;
import com.carrental.dto.UserResponse;
import com.carrental.service.AuthService;
import com.carrental.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Users", description = "User management endpoints")
public class UserController {

    private final UserService userService;
    private final AuthService authService;

    /**
     * POST /api/users - Register a new user (convenience endpoint)
     */
    @PostMapping
    @Operation(summary = "Create a user", description = "Register a new customer or admin user")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody RegisterRequest request) {
        var authResp = authService.register(request);
        UserResponse user = UserResponse.builder()
                .id(authResp.getId())
                .name(authResp.getName())
                .email(authResp.getEmail())
                .phone(request.getPhone())
                .role(authResp.getRole())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    /**
     * GET /api/users/{id} - Get user profile by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a user's profile by their ID")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    /**
     * GET /api/users - Get all users (Admin only)
     */
    @GetMapping
    @Operation(summary = "Get all users", description = "Retrieve all registered users (Admin)")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
