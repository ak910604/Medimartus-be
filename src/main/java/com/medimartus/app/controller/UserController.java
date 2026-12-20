package com.medimartus.app.controller;

import com.medimartus.app.dto.user.UserDtos.UserProfileDto;
import com.medimartus.app.dto.user.UserDtos.UserProfileResponseDto;
import com.medimartus.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<UserProfileResponseDto> getUserDetails(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(userService.getUserDetails(authorizationHeader));
    }

    @PutMapping
    public ResponseEntity<UserProfileResponseDto> updateUserDetails(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody UserProfileDto request) {
        return ResponseEntity.ok(userService.updateUserDetails(authorizationHeader, request));
    }
}
