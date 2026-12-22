package com.medimartus.app.repository;

import com.medimartus.app.entity.HealthIssueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HealthIssueRepo extends JpaRepository<HealthIssueEntity, Integer> {
    List<HealthIssueEntity> findAllByTopHealth(Boolean aTrue);
}
