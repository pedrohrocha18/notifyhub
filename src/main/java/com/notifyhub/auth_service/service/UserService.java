package com.notifyhub.auth_service.service;

import com.notifyhub.auth_service.dto.CreateUserRequestDto;
import com.notifyhub.auth_service.dto.UserResponseDto;
import com.notifyhub.auth_service.entity.User;
import com.notifyhub.auth_service.enums.UserRole;
import com.notifyhub.auth_service.exception.UserAlreadyExistsException;
import com.notifyhub.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDto create(CreateUserRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.email())) {
            throw new UserAlreadyExistsException();
        }

        User user = new User();
        user.setName(requestDto.name());
        user.setEmail(requestDto.email());
        user.setPassword(passwordEncoder.encode(requestDto.password()));
        user.setRole(UserRole.USER);

        User savedUser = userRepository.save(user);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }
}
