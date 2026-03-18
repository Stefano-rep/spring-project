package com.stefano.order_management_api.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stefano.order_management_api.mapper.UserMapper;
import com.stefano.order_management_api.model.dto.UpdateUserRequest;
import com.stefano.order_management_api.model.dto.UserResponse;
import com.stefano.order_management_api.model.entity.User;
import com.stefano.order_management_api.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return service.getAllUsers(pageable).map(UserMapper::toResponse);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable UUID id) {
        return UserMapper.toResponse(service.getUserById(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateUser(@PathVariable UUID id, @Valid @RequestBody UpdateUserRequest request) {
        User updatedUser = UserMapper.toEntity(request);
        User result = service.updateUser(id, updatedUser);
        return ResponseEntity.ok(UserMapper.toResponse(result));
    }

    @GetMapping("/search")
    public UserResponse getUserByEmail(@RequestParam String email) {
        return UserMapper.toResponse(service.getUserByEmail(email));
    }

}
