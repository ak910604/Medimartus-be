package com.medimartus.app.dto.address;

import java.util.List;

public class AddressDtos {

    public record AddressResponseDto(
            List<AddressItemDto> items
    ) {}

    public record AddressItemDto(
            Integer id,
            String name,
            String line,
            String city,
            String state,
            String pin,
            Boolean isDefault
    ) {}

    public record AddressUpdateRequestDto(
            String operation,
            Integer id,
            AddressPayloadDto address
    ) {}

    public record AddressPayloadDto(
            Integer id,
            String name,
            String line,
            String city,
            String state,
            String pin,
            Boolean isDefault
    ) {}
}
