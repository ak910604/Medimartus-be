package com.medimartus.app.repository;

import com.medimartus.app.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {

    @Query("SELECT DISTINCT o FROM OrderEntity o LEFT JOIN FETCH o.orderItems WHERE o.userId = :userId ORDER BY o.orderDate DESC")
    List<OrderEntity> findByUserIdWithItems(@Param("userId") Integer userId);
}
