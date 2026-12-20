package com.medimartus.app.service;

import com.medimartus.app.dto.user.UserDtos.UserProfileDto;
import com.medimartus.app.dto.user.UserDtos.UserProfileResponseDto;
import com.medimartus.app.entity.UserEntity;
import com.medimartus.app.repository.UserRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;

    @Transactional(readOnly = true)
    public UserProfileResponseDto getUserDetails(String authHeader) {
        Integer userId = extractUserIdFromHeader(authHeader);

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return mapToResponse(user);
    }

    @Transactional
    public UserProfileResponseDto updateUserDetails(String authHeader, UserProfileDto request) {
        Integer userId = extractUserIdFromHeader(authHeader);

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (request.email() != null && !request.email().isBlank()) {
            String trimmedEmail = request.email().trim();
            if (userRepository.existsByEmailAndUserIdNot(trimmedEmail, userId)) {
                throw new IllegalArgumentException("Email is already in use by another account");
            }
            user.setEmail(trimmedEmail);
        }

        if (request.mobileNumber() != null && !request.mobileNumber().isBlank()) {
            String trimmedMobile = request.mobileNumber().trim();
            if (userRepository.existsByMobileNumberAndUserIdNot(trimmedMobile, userId)) {
                throw new IllegalArgumentException("Mobile number is already in use by another account");
            }
            user.setMobileNumber(trimmedMobile);
        }

        if (request.firstName() != null) {
            user.setFirstName(request.firstName().trim());
        }

        if (request.lastName() != null) {
            user.setLastName(request.lastName().trim());
        }

        // Keep fullName synchronized
        String full = ((user.getFirstName() != null ? user.getFirstName() : "") + " " +
                (user.getLastName() != null ? user.getLastName() : "")).trim();
        if (!full.isEmpty()) {
            user.setFullName(full);
        }

        UserEntity updatedUser = userRepository.save(user);
        return mapToResponse(updatedUser);
    }

    private UserProfileResponseDto mapToResponse(UserEntity user) {
        String firstName = user.getFirstName();
        String lastName = user.getLastName();

        // Fallback if user signed up via Google and only fullName was populated
        if (firstName == null && lastName == null && user.getFullName() != null && !user.getFullName().isBlank()) {
            String[] parts = user.getFullName().trim().split("\\s+", 2);
            firstName = parts[0];
            lastName = parts.length > 1 ? parts[1] : "";
        }

        UserProfileDto profile = new UserProfileDto(
                firstName != null ? firstName : "",
                lastName != null ? lastName : "",
                user.getEmail() != null ? user.getEmail() : "",
                user.getMobileNumber() != null ? user.getMobileNumber() : ""
        );

        return new UserProfileResponseDto(profile);
    }

    private Integer extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtUtil.extractUserId(token);
    }
}
