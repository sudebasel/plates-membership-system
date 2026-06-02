package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.UserRequest;
import com.perfumestore.dto.response.UserResponse;
import com.perfumestore.entity.MembershipPackage;
import com.perfumestore.entity.User;
import com.perfumestore.exception.BusinessException;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.MembershipPackageMapper;
import com.perfumestore.mapper.UserMapper;
import com.perfumestore.repository.MembershipPackageRepository;
import com.perfumestore.repository.UserRepository;
import com.perfumestore.service.abstracts.IUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final MembershipPackageRepository membershipPackageRepository;
    private final UserMapper userMapper;
    private final MembershipPackageMapper membershipPackageMapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, MembershipPackageRepository membershipPackageRepository, UserMapper userMapper, MembershipPackageMapper membershipPackageMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.membershipPackageRepository = membershipPackageRepository;
        this.userMapper = userMapper;
        this.membershipPackageMapper = membershipPackageMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toResponseWithPackage)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return toResponseWithPackage(user);
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }
        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getMembershipPackageId() != null) {
            MembershipPackage membershipPackage = membershipPackageRepository.findById(request.getMembershipPackageId())
                    .orElseThrow(() -> new ResourceNotFoundException("Membership package not found"));
            user.setMembershipPackage(membershipPackage);
        }
        User savedUser = userRepository.save(user);
        return toResponseWithPackage(savedUser);
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setGender(User.Gender.valueOf(request.getGender().toUpperCase()));
        user.setNotes(request.getNotes());
        if (request.getMembershipPackageId() != null) {
            MembershipPackage membershipPackage = membershipPackageRepository.findById(request.getMembershipPackageId())
                    .orElseThrow(() -> new ResourceNotFoundException("Membership package not found"));
            user.setMembershipPackage(membershipPackage);
        }
        User updatedUser = userRepository.save(user);
        return toResponseWithPackage(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<UserResponse> findByNameContaining(String name) {
        return userRepository.findByFirstNameContaining(name).stream()
                .map(this::toResponseWithPackage)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> findByGender(String gender) {
        return userRepository.findByGender(User.Gender.valueOf(gender.toUpperCase())).stream()
                .map(this::toResponseWithPackage)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> findByNotesContaining(String notes) {
        return userRepository.findByNotesContaining(notes).stream()
                .map(this::toResponseWithPackage)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> findByGenderAndNotesContaining(String gender, String notes) {
        return userRepository.findByGenderAndNotesContaining(User.Gender.valueOf(gender.toUpperCase()), notes).stream()
                .map(this::toResponseWithPackage)
                .collect(Collectors.toList());
    }

    private UserResponse toResponseWithPackage(User user) {
        UserResponse response = userMapper.toResponse(user);
        if (user.getMembershipPackage() != null) {
            response.setMembershipPackage(membershipPackageMapper.toResponse(user.getMembershipPackage()));
        }
        return response;
    }
}
