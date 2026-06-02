package com.perfumestore.controller;

import com.perfumestore.dto.request.UserRequest;
import com.perfumestore.dto.response.UserResponse;
import com.perfumestore.service.abstracts.IUserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<UserResponse>> findByNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(userService.findByNameContaining(name));
    }

    @GetMapping("/search/gender")
    public ResponseEntity<List<UserResponse>> findByGender(@RequestParam String gender) {
        return ResponseEntity.ok(userService.findByGender(gender));
    }

    @GetMapping("/search/notes")
    public ResponseEntity<List<UserResponse>> findByNotesContaining(@RequestParam String notes) {
        return ResponseEntity.ok(userService.findByNotesContaining(notes));
    }

    @GetMapping("/search/gender-notes")
    public ResponseEntity<List<UserResponse>> findByGenderAndNotesContaining(@RequestParam String gender, @RequestParam String notes) {
        return ResponseEntity.ok(userService.findByGenderAndNotesContaining(gender, notes));
    }
}
