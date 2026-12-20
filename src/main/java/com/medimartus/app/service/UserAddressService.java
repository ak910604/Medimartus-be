package com.medimartus.app.service;

import com.medimartus.app.dto.address.AddressDtos.*;
import com.medimartus.app.entity.UserAddressEntity;
import com.medimartus.app.repository.UserAddressRepository;
import com.medimartus.app.utils.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserAddressService {

    private final UserAddressRepository addressRepository;
    private final JwtUtil jwtUtil;

    public UserAddressService(UserAddressRepository addressRepository, JwtUtil jwtUtil) {
        this.addressRepository = addressRepository;
        this.jwtUtil = jwtUtil;
    }

    @Transactional(readOnly = true)
    public AddressResponseDto getUserAddresses(String authHeader) {
        Integer userId = extractUserIdFromHeader(authHeader);
        return fetchAddressList(userId);
    }

    @Transactional
    public AddressResponseDto updateAddresses(String authHeader, AddressUpdateRequestDto request) {
        Integer userId = extractUserIdFromHeader(authHeader);

        if (request == null || request.operation() == null) {
            throw new IllegalArgumentException("Operation is required (add, update, delete)");
        }

        String operation = request.operation().trim().toLowerCase();

        switch (operation) {
            case "add" -> handleAdd(userId, request.address());
            case "update" -> handleUpdate(userId, request);
            case "delete" -> handleDelete(userId, request);
            default -> throw new IllegalArgumentException("Unsupported operation: " + request.operation());
        }

        return fetchAddressList(userId);
    }

    private void handleAdd(Integer userId, AddressPayloadDto payload) {
        validatePayload(payload);

        long existingCount = addressRepository.countByUserId(userId);
        boolean shouldBeDefault = Boolean.TRUE.equals(payload.isDefault()) || existingCount == 0;

        if (shouldBeDefault && existingCount > 0) {
            addressRepository.clearDefaultForUser(userId);
        }

        UserAddressEntity entity = new UserAddressEntity();
        entity.setUserId(userId);
        applyFields(payload, entity);
        entity.setIsDefault(shouldBeDefault);

        addressRepository.save(entity);
    }

    private void handleUpdate(Integer userId, AddressUpdateRequestDto request) {
        AddressPayloadDto payload = request.address();
        Integer addressId = resolveAddressId(request);

        UserAddressEntity entity = addressRepository.findByAddressIdAndUserId(addressId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Address not found with id: " + addressId));

        if (payload != null) {
            if (Boolean.TRUE.equals(payload.isDefault()) && !Boolean.TRUE.equals(entity.getIsDefault())) {
                addressRepository.clearDefaultForUser(userId);
                entity.setIsDefault(true);
            } else if (payload.isDefault() != null) {
                entity.setIsDefault(payload.isDefault());
            }

            if (!isBlank(payload.name())) entity.setName(payload.name().trim());
            if (!isBlank(payload.line())) entity.setLine(payload.line().trim());
            if (!isBlank(payload.city())) entity.setCity(payload.city().trim());
            if (!isBlank(payload.state())) entity.setState(payload.state().trim());
            if (!isBlank(payload.pin())) entity.setPin(payload.pin().trim());
        }

        addressRepository.save(entity);
    }

    private void handleDelete(Integer userId, AddressUpdateRequestDto request) {
        Integer addressId = resolveAddressId(request);

        UserAddressEntity entity = addressRepository.findByAddressIdAndUserId(addressId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Address not found with id: " + addressId));

        boolean wasDefault = Boolean.TRUE.equals(entity.getIsDefault());
        addressRepository.delete(entity);

        if (wasDefault) {
            List<UserAddressEntity> remaining = addressRepository.findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId);
            if (!remaining.isEmpty()) {
                UserAddressEntity nextDefault = remaining.get(0);
                nextDefault.setIsDefault(true);
                addressRepository.save(nextDefault);
            }
        }
    }

    private Integer resolveAddressId(AddressUpdateRequestDto request) {
        if (request.id() != null) {
            return request.id();
        }
        if (request.address() != null && request.address().id() != null) {
            return request.address().id();
        }
        throw new IllegalArgumentException("Address id is required for this operation");
    }

    private void validatePayload(AddressPayloadDto payload) {
        if (payload == null
                || isBlank(payload.name())
                || isBlank(payload.line())
                || isBlank(payload.city())
                || isBlank(payload.state())
                || isBlank(payload.pin())) {
            throw new IllegalArgumentException("name, line, city, state, and pin are required");
        }
    }

    private void applyFields(AddressPayloadDto payload, UserAddressEntity entity) {
        entity.setName(payload.name().trim());
        entity.setLine(payload.line().trim());
        entity.setCity(payload.city().trim());
        entity.setState(payload.state().trim());
        entity.setPin(payload.pin().trim());
    }

    private AddressResponseDto fetchAddressList(Integer userId) {
        List<AddressItemDto> items = addressRepository.findByUserIdOrderByIsDefaultDescCreatedAtDesc(userId)
                .stream()
                .map(a -> new AddressItemDto(
                        a.getAddressId(),
                        a.getName(),
                        a.getLine(),
                        a.getCity(),
                        a.getState(),
                        a.getPin(),
                        a.getIsDefault()
                ))
                .toList();

        return new AddressResponseDto(items);
    }

    private boolean isBlank(String str) {
        return str == null || str.isBlank();
    }

    private Integer extractUserIdFromHeader(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Missing or invalid Authorization header");
        }
        return jwtUtil.extractUserId(authHeader.substring(7));
    }
}
