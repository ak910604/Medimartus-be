package com.medimartus.app.controller;

import com.medimartus.app.dto.carousel.CarouselDtos.CarouselResponseDto;
import com.medimartus.app.service.HeroCarouselService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/carousel")
public class HeroCarouselController {

    @Autowired
    private HeroCarouselService carouselService;

    @GetMapping
    public ResponseEntity<CarouselResponseDto> getCarousel() {
        return ResponseEntity.ok(carouselService.getActiveCarousels());
    }
}
