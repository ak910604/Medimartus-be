package com.medimartus.app.repository;

import com.medimartus.app.entity.CartItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItemEntity, Integer> {

    @Query("SELECT c FROM CartItemEntity c JOIN FETCH c.product WHERE c.userId = :userId ORDER BY c.createdAt DESC")
    List<CartItemEntity> findByUserIdWithProduct(@Param("userId") Integer userId);

    Optional<CartItemEntity> findByUserIdAndProduct_ProductId(Integer userId, Integer productId);

    @Modifying
    @Query("DELETE FROM CartItemEntity c WHERE c.userId = :userId AND c.product.productId = :productId")
    void deleteByUserIdAndProductId(@Param("userId") Integer userId, @Param("productId") Integer productId);

    @Modifying
    @Query("DELETE FROM CartItemEntity c WHERE c.userId = :userId")
    void deleteAllByUserId(@Param("userId") Integer userId);
}
