package com.medimartus.app.service;

import com.medimartus.app.dto.carousel.CarouselDtos.CarouselResponseDto;
import com.medimartus.app.dto.carousel.CarouselDtos.CarouselSlideDto;
import com.medimartus.app.entity.HeroCarouselEntity;
import com.medimartus.app.repository.HeroCarouselRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HeroCarouselService {

    private final HeroCarouselRepository carouselRepository;

    public HeroCarouselService(HeroCarouselRepository carouselRepository) {
        this.carouselRepository = carouselRepository;
    }

    @Transactional(readOnly = true)
    public CarouselResponseDto getActiveCarousels() {
        List<HeroCarouselEntity> slides = carouselRepository.findByIsActiveTrueOrderByDisplayOrderAsc();

        List<CarouselSlideDto> data = slides.stream()
                .map(slide -> new CarouselSlideDto(
                        slide.getImage() != null ? slide.getImage() : "",
                        slide.getKicker(),
                        slide.getTitle(),
                        slide.getSubtitle(),
                        slide.getButtonText(),
                        slide.getButtonLink(),
                        slide.getTone()
                ))
                .toList();

        return new CarouselResponseDto(data);
    }
}
