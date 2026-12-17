package com.medimartus.app.repository;

import com.medimartus.app.entity.MobileLoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MobileLoginRepo extends JpaRepository<MobileLoginEntity, Integer> {
}
