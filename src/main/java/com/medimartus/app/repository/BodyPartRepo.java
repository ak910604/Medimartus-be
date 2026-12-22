package com.medimartus.app.repository;

import com.medimartus.app.entity.BodyPartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BodyPartRepo extends JpaRepository<BodyPartEntity, Integer> {
    List<BodyPartEntity> findAllByTopPart(Boolean aTrue);
}
