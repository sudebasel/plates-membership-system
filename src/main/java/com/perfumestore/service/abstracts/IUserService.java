package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.UserRequest;
import com.perfumestore.dto.response.UserResponse;

import java.util.List;

public interface IUserService {
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse createUser(UserRequest request);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
    List<UserResponse> findByNameContaining(String name);
    List<UserResponse> findByGender(String gender);
    List<UserResponse> findByNotesContaining(String notes);
    List<UserResponse> findByGenderAndNotesContaining(String gender, String notes);
}
