package com.pcd.gdss.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.pcd.gdss.models.User;
import com.pcd.gdss.payload.SignupRequest;
import com.pcd.gdss.repositories.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Error: Email is already taken!");
        }

        String role = (request.getRole() == null || request.getRole().isEmpty()) ? "DECIDER" : request.getRole();

        User user = new User(
            request.getUsername(),
            request.getEmail(),
            request.getPhoneNumber(),
            passwordEncoder.encode(request.getPassword()),
            role
        );

        return userRepository.save(user);
    }
}
