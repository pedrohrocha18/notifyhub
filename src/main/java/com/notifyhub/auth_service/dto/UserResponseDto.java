package com.notifyhub.auth_service.dto;

import com.notifyhub.auth_service.enums.UserRole;

import java.util.UUID;

public record UserResponseDto(
        UUID id,
        String name,
        String email,
        UserRole role
) {
}
