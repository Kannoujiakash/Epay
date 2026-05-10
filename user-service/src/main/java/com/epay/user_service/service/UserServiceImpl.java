package com.epay.user_service.service;

import com.epay.user_service.dto.LoginResponse;
import com.epay.user_service.entity.Users;
import com.epay.user_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public Users createUser(Users users) {
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        return (Users) userRepository.save(users);
    }

    @Override
    public Optional<Users> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<LoginResponse> login(String email, String password) {
        Optional<Users> usersOptional = userRepository.findByEmail(email);
        if(usersOptional.isPresent()){
            Users users  = usersOptional.get();
            if(passwordEncoder.matches(password, users.getPassword())){
                LoginResponse loginResponse = new LoginResponse(users.getId(), users.getName(), users.getEmail(), "Login successful");
                return Optional.of(loginResponse);
            }
        }
        return Optional.empty();
    }
}
