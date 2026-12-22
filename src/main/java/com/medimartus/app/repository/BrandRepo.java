package com.medimartus.app.repository;

import com.medimartus.app.entity.BrandEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrandRepo extends JpaRepository<BrandEntity, Integer> {
    List<BrandEntity> findAllByTopBrand(Boolean aTrue);
}
