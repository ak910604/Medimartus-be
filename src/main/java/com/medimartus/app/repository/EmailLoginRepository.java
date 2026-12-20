package com.medimartus.app.repository;

import com.medimartus.app.entity.EmailLoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmailLoginRepository extends JpaRepository<EmailLoginEntity, Integer> {
    Optional<EmailLoginEntity> findByGoogleId(String googleId);
    Optional<EmailLoginEntity> findByEmail(String email);
}
