package com.klu.service;

import com.klu.dto.LoginRequest;
import com.klu.dto.RegisterRequest;
import com.klu.entity.User;
import com.klu.exception.DuplicateUserException;
import com.klu.exception.InvalidCredentialsException;
import com.klu.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public User register(RegisterRequest request) {

        String username = request.getUsername().trim();
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByUsername(username)) {
            throw new DuplicateUserException("Username already exists");
        }

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateUserException("Email already exists");
        }

        User user = new User();

        user.setUsername(username);
        user.setEmail(email);

        // Never store the raw password.
        user.setPassword(passwordEncoder.encode(request.getPassword())); 

        return userRepository.save(user);
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByUsername(
                request.getUsername().trim()
        ).orElseThrow(() ->
                new InvalidCredentialsException(
                        "Invalid username or password"
                )
        );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new InvalidCredentialsException(
                    "Invalid username or password"
            );
        }

        // Generate JWT after successful login
        String token = jwtService.generateToken(user.getUsername());

        // Temporary debugging output
        System.out.println("========== NEW TOKEN GENERATED ==========");
        System.out.println(token);
        System.out.println("=========================================");

        return token;
    }
}