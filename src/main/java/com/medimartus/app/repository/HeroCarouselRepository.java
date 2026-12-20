package com.medimartus.app.repository;

import com.medimartus.app.entity.HeroCarouselEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HeroCarouselRepository extends JpaRepository<HeroCarouselEntity, Integer> {

    List<HeroCarouselEntity> findByIsActiveTrueOrderByDisplayOrderAsc();
}
