package com.example.reg.service;

import com.example.reg.model.User;
import com.example.reg.repository.UserRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Optional;

public class AuthService {
    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    
    public Optional<User> login(String username, String password) {
        String h = hash(password);
        return userRepo.findByUsername(username)
                       .filter(u -> u.getPasswordHash().equals(h));
    }

    
    public void register(String username, String password, String fullName, String studentId) {
        if (username == null || username.isBlank() ||
            password == null || password.isBlank()) {
            throw new IllegalArgumentException("Username/password is empty");
        }
        if (userRepo.exists(username)) {
            throw new IllegalStateException("Username already exists");
        }
        userRepo.save(new User(username, hash(password), studentId, fullName));
    }
    public void resetPassword(String username, String newPassword) {
    if (username == null || username.isBlank() || newPassword == null || newPassword.isBlank()) {
        throw new IllegalArgumentException("Username/password is empty");
    }
    if (!userRepo.exists(username)) {
        throw new IllegalStateException("Username does not exist");
    }
    userRepo.updatePasswordHash(username, hash(newPassword));
}

    
    public static String hash(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest(s.getBytes(StandardCharsets.UTF_8)));
        }   catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}

