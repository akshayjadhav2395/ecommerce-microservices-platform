package com.akshay.ecommerce.user.service;

import com.akshay.ecommerce.user.dto.request.UserRequest;
import com.akshay.ecommerce.user.dto.request.UserUpdateRequest;
import com.akshay.ecommerce.user.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse registerUser(UserRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(long id);
    UserResponse updateUser(long id, UserUpdateRequest request);
    void deleteUser(long id);

}
