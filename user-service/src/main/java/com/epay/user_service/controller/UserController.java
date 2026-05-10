package com.epay.user_service.controller;


import com.epay.user_service.dto.LoginRequest;
import com.epay.user_service.dto.LoginResponse;
import com.epay.user_service.entity.Users;
import com.epay.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/epay/user/")
public class UserController {

    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Users> createUser(@RequestBody Users users){

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable UUID id){

        return userService.getUserById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/allUsers")
    public ResponseEntity<List<Users>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        Optional<LoginResponse> loginResponse = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        if ((loginResponse.isPresent())) {

            return ResponseEntity.ok(loginResponse.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }
}
