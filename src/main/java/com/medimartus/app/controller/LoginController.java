package com.medimartus.app.controller;

import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.dto.login.LoginResponse;
import com.medimartus.app.service.MobileLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/auth")
public class LoginController {
    @Autowired
    private MobileLoginService mobileLoginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(mobileLoginService.getAuthentication(loginRequest));
    }
}