package com.medimartus.app.service;

import com.medimartus.app.dao.MobileLoginDao;
import com.medimartus.app.dto.google.GoogleSignInResponse;
import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.dto.login.LoginResponse;
import com.medimartus.app.dto.validate.ValidateRequest;
import com.medimartus.app.entity.MobileLoginEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;

@Component
public class MobileLoginService {
    @Autowired
    private MobileLoginDao mobileLoginDao;
    @Autowired
    private PasswordHashService passwordHashService;

    public GoogleSignInResponse authentication(LoginRequest loginRequest) {
        return mobileLoginDao.addMobileLoginData(loginRequest);
    }

    public String getAuthenticate(ValidateRequest validateRequest) {
        Optional<MobileLoginEntity> mobileLoginEntity = mobileLoginDao.getMobileLoginData(validateRequest.getMobileNumber(), LocalDateTime.now(ZoneOffset.UTC));
        if (mobileLoginEntity.isPresent() && validateRequest.getOtp().equals(mobileLoginEntity.get().getOtpCode())
                && passwordHashService.verifyPassword(validateRequest.getMobileNumber(), mobileLoginEntity.get().getPasswordHash())) {
            return "Otp Verified";
        }
        return "Otp failed to validate";
    }
}
