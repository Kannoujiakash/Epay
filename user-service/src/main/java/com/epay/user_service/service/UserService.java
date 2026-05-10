package com.epay.user_service.service;

import com.epay.user_service.dto.LoginResponse;
import com.epay.user_service.entity.Users;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    Users createUser(Users users);

    Optional<Users> getUserById(UUID id);

    List<Users> getAllUsers();
    Optional<LoginResponse> login(String email, String password);
}