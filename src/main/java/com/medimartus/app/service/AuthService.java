package com.medimartus.app.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;

import com.medimartus.app.dto.google.GoogleSignInRequest;
import com.medimartus.app.dto.login.AuthDtos;
import com.medimartus.app.entity.UserEntity;
import com.medimartus.app.repository.UserRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GoogleAuthService googleAuthService;
    private final JwtUtil jwtUtil;

    public AuthService(
            JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthDtos.AuthResponse loginWithWhatsApp(String mobileNumber, String otp) {
        // 1. Plug in your existing WhatsApp OTP validation check here
        // e.g., otpService.verifyWhatsAppOtp(mobileNumber, otp);

        // 2. Find existing user or create a new one
        UserEntity user = userRepository.findByMobileNumber(mobileNumber)
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setMobileNumber(mobileNumber);
                    newUser.setAuthProvider("WHATSAPP");
                    return userRepository.save(newUser);
                });

        // 3. Issue unified JWT
        String token = jwtUtil.generateToken(user.getUserId(), user.getMobileNumber(), "WHATSAPP");
        return new AuthDtos.AuthResponse(token, user.getUserId(), "WHATSAPP");
    }

    @Transactional
    public AuthDtos.AuthResponse loginWithGoogle(AuthDtos.GoogleLoginRequest request) throws Exception {
        // 1. Verify token using your existing GoogleAuthService
        GoogleIdToken.Payload payload = googleAuthService.verifyToken(request.idToken());

        String googleSub = payload.getSubject();
        String email = payload.getEmail();
        String name = (String) payload.get("name");

        // 2. Find by googleSub (or email) or create a new user
        UserEntity user = userRepository.findByGoogleSub(googleSub)
                .or(() -> userRepository.findByEmail(email))
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setEmail(email);
                    newUser.setFullName(name);
                    newUser.setAuthProvider("GOOGLE");
                    return newUser;
                });

        user.setGoogleSub(googleSub);
        if (user.getFullName() == null) {
            user.setFullName(name);
        }
        user = userRepository.save(user);

        // 3. Issue unified JWT
        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail(), "GOOGLE");
        return new AuthDtos.AuthResponse(token, user.getUserId(), "GOOGLE");
    }
}
