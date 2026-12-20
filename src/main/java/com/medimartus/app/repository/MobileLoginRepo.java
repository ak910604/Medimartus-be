package com.medimartus.app.repository;

import com.medimartus.app.entity.MobileLoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface MobileLoginRepo extends JpaRepository<MobileLoginEntity, Integer> {
    Optional<MobileLoginEntity> findTop1ByMobileNumberAndOtpExpiresAtAfterOrderByCreatedAtDesc(String mobileNumber, LocalDateTime now);

    MobileLoginEntity findByMobileNumber(String mobileNumber);
}
