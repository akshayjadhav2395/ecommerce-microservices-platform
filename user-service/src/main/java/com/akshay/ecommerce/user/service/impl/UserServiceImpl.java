package com.akshay.ecommerce.user.service.impl;

import com.akshay.ecommerce.user.dto.request.UserRequest;
import com.akshay.ecommerce.user.dto.request.UserUpdateRequest;
import com.akshay.ecommerce.user.dto.response.UserResponse;
import com.akshay.ecommerce.user.entity.User;
import com.akshay.ecommerce.user.entity.UserRole;
import com.akshay.ecommerce.user.exception.ResourceAlreadyExistsException;
import com.akshay.ecommerce.user.exception.ResourceNotFoundException;
import com.akshay.ecommerce.user.repository.UserRepository;
import com.akshay.ecommerce.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @Override
    public UserResponse registerUser(UserRequest request) {

        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new ResourceAlreadyExistsException("user with email: " + request.getEmail() + " already present !");
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserRole.CUSTOMER);
        user.setPhone(request.getPhone());

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> mapToResponse(user))
                .toList();
    }

    @Override
    public UserResponse getUserById(long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with userId: " + id + " not found !"));

        return mapToResponse(user);
    }

    @Override
    public UserResponse updateUser(long id, UserUpdateRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with userId: " + id + " not found !"));

        if (!user.getEmail().equalsIgnoreCase(request.getEmail())
            && userRepository.existsByEmail(request.getEmail())) {

            throw new ResourceAlreadyExistsException("User with email: " + request.getEmail() + " already exists !");
        }

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    @Override
    public void deleteUser(long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with userId: " + id + " not found !"));

        userRepository.delete(user);
    }

    private UserResponse mapToResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .active(user.isActive())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
