package com.medimartus.app.repository;

import com.medimartus.app.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {

    @Query("SELECT DISTINCT o FROM OrderEntity o LEFT JOIN FETCH o.orderItems WHERE o.userId = :userId ORDER BY o.orderDate DESC")
    List<OrderEntity> findByUserIdWithItems(@Param("userId") Integer userId);

    @Query(value = """
        SELECT COUNT(*) > 0\s
        FROM orders o\s
        JOIN order_items oi ON o.order_id = oi.order_id\s
        WHERE o.user_id = :userId\s
          AND oi.product_id = :productId\s
          AND o.status = 'DELIVERED'
       \s""", nativeQuery = true)
    boolean hasUserPurchasedProduct(@Param("userId") Long userId, @Param("productId") Long productId);

    Optional<OrderEntity> findByOrderCode(String orderCode);
}
