package com.medimartus.app.controller;

import com.medimartus.app.dto.address.AddressDtos.AddressResponseDto;
import com.medimartus.app.dto.address.AddressDtos.AddressUpdateRequestDto;
import com.medimartus.app.service.UserAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/addresses")
public class UserAddressController {

    @Autowired
    private UserAddressService addressService;

    @GetMapping
    public ResponseEntity<AddressResponseDto> getAddresses(
            @RequestHeader("Authorization") String authorizationHeader) {
        return ResponseEntity.ok(addressService.getUserAddresses(authorizationHeader));
    }

    @PostMapping("/update")
    public ResponseEntity<AddressResponseDto> updateAddresses(
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestBody AddressUpdateRequestDto request) {
        return ResponseEntity.ok(addressService.updateAddresses(authorizationHeader, request));
    }
}
