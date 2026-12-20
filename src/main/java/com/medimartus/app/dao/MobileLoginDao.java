package com.medimartus.app.dao;

import com.medimartus.app.dto.google.GoogleSignInResponse;
import com.medimartus.app.dto.login.LoginRequest;
import com.medimartus.app.entity.MobileLoginEntity;
import com.medimartus.app.repository.MobileLoginRepo;
import com.medimartus.app.service.PasswordHashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class MobileLoginDao {
    @Autowired
    private MobileLoginRepo mobileLoginRepo;
    @Autowired
    private PasswordHashService passwordHashService;

    public GoogleSignInResponse addMobileLoginData(LoginRequest loginRequest) {
        String hash = passwordHashService.hashPassword(loginRequest.getMobileNumber());
        String otp = "123456";
        MobileLoginEntity mobileLoginEntity = mobileLoginRepo.save(MobileLoginEntity.builder().mobileNumber(loginRequest.getMobileNumber())
                .passwordHash(hash).otpCode(otp).otpExpiresAt(LocalDateTime.now().plusMinutes(1))
                .countryCode("+91").build());
        return new GoogleSignInResponse(
                mobileLoginEntity.getUserId(),
                mobileLoginEntity.getEmail(),
                mobileLoginEntity.getFullName(),
                "",
                "",
                "Customer");
    }

    public Optional<MobileLoginEntity> getMobileLoginData(String mobileNumber, LocalDateTime now) {
        return mobileLoginRepo.findTop1ByMobileNumberAndOtpExpiresAtAfterOrderByCreatedAtDesc(mobileNumber, now);
    }
}
