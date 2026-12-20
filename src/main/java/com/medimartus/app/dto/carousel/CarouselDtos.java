package com.medimartus.app.dto.carousel;

import java.util.List;

public class CarouselDtos {

    public record CarouselResponseDto(
            List<CarouselSlideDto> data
    ) {}

    public record CarouselSlideDto(
            String image,
            String kicker,
            String title,
            String subtitle,
            String buttonText,
            String buttonLink,
            String tone
    ) {}
}
