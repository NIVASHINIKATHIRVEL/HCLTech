package com.example.booksapi.service;

import com.example.booksapi.dto.RegisterRequest;
import com.example.booksapi.dto.RegisterResponse;
import com.example.booksapi.entity.AppUser;
import com.example.booksapi.entity.Role;
import com.example.booksapi.repository.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already taken");
        }

        AppUser user = userRepository.save(new AppUser(
            request.username(),
            passwordEncoder.encode(request.password()),
            Role.USER));
        return new RegisterResponse(user.getUsername(), user.getRole());
    }
}
