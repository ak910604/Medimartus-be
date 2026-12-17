package com.medimartus.app.service;

import com.medimartus.app.dao.MobileLoginDao;
import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.dto.login.LoginResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MobileLoginService {
    @Autowired
    private MobileLoginDao mobileLoginDao;

    public LoginResponse getAuthentication(LoginRequest loginRequest) {
        return LoginResponse.builder().hash("").build();
    }
}
