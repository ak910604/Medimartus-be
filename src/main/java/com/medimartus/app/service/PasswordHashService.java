package com.medimartus.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordHashService {
    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1. Hashing before saving to MySQL
    public String hashPassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    // 2. Verifying during login
    public boolean verifyPassword(String rawPassword, String storedHashFromDb) {
        return passwordEncoder.matches(rawPassword, storedHashFromDb);
    }
}
