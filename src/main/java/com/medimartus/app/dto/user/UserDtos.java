package com.medimartus.app.dto.user;

public class UserDtos {

    public record UserProfileDto(
            String firstName,
            String lastName,
            String email,
            String mobileNumber
    ) {}

    public record UserProfileResponseDto(
            UserProfileDto data
    ) {}
}
