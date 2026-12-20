package com.medimartus.app.repository;

import com.medimartus.app.entity.UserAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAddressRepository extends JpaRepository<UserAddressEntity, Integer> {

    List<UserAddressEntity> findByUserIdOrderByIsDefaultDescCreatedAtDesc(Integer userId);

    Optional<UserAddressEntity> findByAddressIdAndUserId(Integer addressId, Integer userId);

    long countByUserId(Integer userId);

    @Modifying
    @Query("UPDATE UserAddressEntity a SET a.isDefault = false WHERE a.userId = :userId")
    void clearDefaultForUser(@Param("userId") Integer userId);
}
