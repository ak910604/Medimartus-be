package com.medimartus.app.dto.login;

import lombok.Data;

@Data
public class LoginRequest {
    private String mobileNumber;
    private String token;
    private String authProvider;
    private String accessToken;
    private String email;
}
