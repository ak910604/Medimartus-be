package com.medimartus.app.dto.login;

public class AuthDtos {

    public record WhatsAppVerifyRequest(
            String mobileNumber,
            String otp
    ) {}

    public record GoogleLoginRequest(
            String idToken
    ) {}

    public record AuthResponse(
            String token,
            Integer userId,
            String authProvider
    ) {}
}
