package com.medimartus.app.dto.jwt;

public record AuthResponseDto(
        String token,
        Integer userId
) {}
