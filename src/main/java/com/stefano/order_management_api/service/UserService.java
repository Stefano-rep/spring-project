package com.stefano.order_management_api.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.stefano.order_management_api.model.entity.User;
import com.stefano.order_management_api.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public Page<User> getAllUsers(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public User getUserById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteUser(UUID id) {
        if(!repository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        repository.deleteById(id);
    }

    public User updateUser(UUID id, User updatedUser) {
        User existingUser = repository.findById(id).orElseThrow();
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        return repository.save(existingUser);
    }

    public User getUserByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }



} 
