package com.perfumestore.mapper;

import com.perfumestore.dto.request.UserRequest;
import com.perfumestore.dto.response.UserResponse;
import com.perfumestore.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        if (user == null) return null;
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phone(user.getPhone())
                .gender(user.getGender() != null ? user.getGender().name() : null)
                .notes(user.getNotes())
                .role(user.getRole() != null ? user.getRole().name() : null)
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    public User toEntity(UserRequest request) {
        if (request == null) return null;
        return User.builder()
                .email(request.getEmail())
                .password(request.getPassword())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .gender(request.getGender() != null ? User.Gender.valueOf(request.getGender()) : null)
                .notes(request.getNotes())
                .role(User.Role.USER)
                .build();
    }
}
