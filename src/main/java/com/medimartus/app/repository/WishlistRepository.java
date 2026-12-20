package com.medimartus.app.repository;

import com.medimartus.app.entity.WishlistEntity;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistRepository extends JpaRepository<WishlistEntity, Integer> {
    List<WishlistEntity> findByUserId(Integer userId);

    boolean existsByUserIdAndProductId(Integer userId, Integer productId);

    @Modifying
    @Query("DELETE FROM WishlistEntity w WHERE w.userId = :userId AND w.product.productId = :productId")
    void deleteByUserIdAndProductId(@Param("userId") Integer userId, @Param("productId") Integer productId);

    @Modifying
    @Query("DELETE FROM WishlistEntity w WHERE w.userId = :userId")
    void deleteAllByUserId(@Param("userId") Integer userId);
}
