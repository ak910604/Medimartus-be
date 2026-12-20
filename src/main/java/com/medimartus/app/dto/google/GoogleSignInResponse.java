package com.medimartus.app.dto.google;

public record GoogleSignInResponse (
    Integer userId,
    String email,
    String name,
    String pictureUrl,
    String accessToken, // Replace with your generated JWT/session token
    String role
){}

