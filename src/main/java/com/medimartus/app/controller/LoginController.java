package com.medimartus.app.controller;

import com.medimartus.app.dto.google.GoogleSignInResponse;
import com.medimartus.app.dto.login.AuthDtos;
import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.dto.login.LoginResponse;
import com.medimartus.app.dto.validate.ValidateRequest;
import com.medimartus.app.restClient.RecaptchaService;
import com.medimartus.app.service.AuthService;
import com.medimartus.app.service.LoginService;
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
    private LoginService loginService;
    @Autowired
    private MobileLoginService mobileLoginService;
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<GoogleSignInResponse> login(@RequestBody LoginRequest loginRequest) throws BadRequestException {
        if (null != loginRequest.getToken() && !recaptchaService.isValidToken(loginRequest.getToken())) {
            throw new BadRequestException("Invalid or expired CAPTCHA token");
        }
        return ResponseEntity.ok(loginService.getLoginData(loginRequest));
    }

    @PostMapping("/validate")
    public ResponseEntity<String> validate(@RequestBody ValidateRequest validateRequest){
        return ResponseEntity.ok(mobileLoginService.getAuthenticate(validateRequest));
    }

    @PostMapping("/whatsapp/verify")
    public ResponseEntity<AuthDtos.AuthResponse> verifyWhatsAppOtp(@RequestBody AuthDtos.WhatsAppVerifyRequest request) {
        AuthDtos.AuthResponse response = authService.loginWithWhatsApp(
                request.mobileNumber(),
                request.otp()
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/google")
    public ResponseEntity<AuthDtos.AuthResponse> googleSignIn(@RequestBody AuthDtos.GoogleLoginRequest request) throws Exception {
        AuthDtos.AuthResponse response = authService.loginWithGoogle(request.idToken());
        return ResponseEntity.ok(response);
    }
}