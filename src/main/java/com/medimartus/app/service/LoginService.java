package com.medimartus.app.service;

import com.medimartus.app.dto.google.GoogleSignInRequest;
import com.medimartus.app.dto.google.GoogleSignInResponse;
import com.medimartus.app.dto.login.LoginRequest;
import org.apache.commons.lang3.StringUtils;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoginService {
    @Autowired
    private GoogleAuthService googleAuthService;
    @Autowired
    private MobileLoginService mobileLoginService;

    public GoogleSignInResponse getLoginData(LoginRequest loginRequest) throws BadRequestException {
        validateAuthProvider(loginRequest);
        if(loginRequest.getAuthProvider().equals("google"))
            return googleAuthService.authenticateWithGoogle(GoogleSignInRequest.builder().idToken(loginRequest.getAccessToken()).build());
        if(loginRequest.getAuthProvider().equals("whatsapp"))
            return mobileLoginService.authentication(loginRequest);
        throw new BadRequestException("Something went error");
    }

    private void validateAuthProvider(LoginRequest loginRequest) throws BadRequestException {
        if(StringUtils.isBlank(loginRequest.getAuthProvider()))
            throw new BadRequestException("auth provider can't be null or blank");
        if(StringUtils.isBlank(loginRequest.getToken()))
            throw new BadRequestException("token can't be null or blank");
        if(loginRequest.getAuthProvider().equals("google")) {
            if (StringUtils.isBlank(loginRequest.getAccessToken()))
                throw new BadRequestException("access token can't be null or blank");
            if (StringUtils.isBlank(loginRequest.getEmail()))
                throw new BadRequestException("email can't be null or blank");
        }
        if(loginRequest.getAuthProvider().equals("whatsapp")) {
            if (StringUtils.isBlank(loginRequest.getMobileNumber()))
                throw new BadRequestException("mobile number can't be null or blank");
        }
    }
}
