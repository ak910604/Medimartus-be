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
    @Query("SELECT w FROM WishlistEntity w WHERE w.user.userId = :userId")
    List<WishlistEntity> findByUserId(Integer userId);

    @Query("SELECT CASE WHEN COUNT(w) > 0 THEN true ELSE false END FROM WishlistEntity w WHERE w.user.userId = :userId AND w.product.productId = :productId")
    boolean existsByUserIdAndProduct(Integer userId, Integer productId);

    @Modifying
    @Query("DELETE FROM WishlistEntity w WHERE w.user.userId = :userId AND w.product.productId = :productId")
    void deleteByUserIdAndProduct(@Param("userId") Integer userId, @Param("productId") Integer productId);

    @Modifying
    @Query("DELETE FROM WishlistEntity w WHERE w.user.userId = :userId")
    void deleteAllByUserId(@Param("userId") Integer userId);
}
