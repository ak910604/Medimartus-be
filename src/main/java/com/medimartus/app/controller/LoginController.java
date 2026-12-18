package com.medimartus.app.controller;

import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.dto.login.LoginResponse;
import com.medimartus.app.dto.validate.ValidateRequest;
import com.medimartus.app.restClient.RecaptchaService;
import com.medimartus.app.service.MobileLoginService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired
    private RecaptchaService recaptchaService;
    @Autowired
    private MobileLoginService mobileLoginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) throws BadRequestException {
        if (null != loginRequest.getToken() && !recaptchaService.isValidToken(loginRequest.getToken())) {
            throw new BadRequestException("Invalid or expired CAPTCHA token");
        }
        return ResponseEntity.ok(mobileLoginService.getAuthentication(loginRequest));
    }

    @PostMapping("/validate")
    public ResponseEntity<String> validate(@RequestBody ValidateRequest validateRequest){
        return ResponseEntity.ok(mobileLoginService.getAuthenticate(validateRequest));
    }
}