package com.medimartus.app.repository;

import com.medimartus.app.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByMobileNumber(String mobileNumber);
    Optional<UserEntity> findByGoogleSub(String googleSub);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmailAndUserIdNot(String email, Integer userId);
    boolean existsByMobileNumberAndUserIdNot(String mobileNumber, Integer userId);
}
