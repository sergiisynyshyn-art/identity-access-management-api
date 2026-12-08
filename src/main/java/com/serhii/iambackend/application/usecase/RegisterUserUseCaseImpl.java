package com.serhii.iambackend.application.usecase;

import com.serhii.iambackend.application.dto.RegisterUserRequest;
import com.serhii.iambackend.application.dto.UserResponse;
import com.serhii.iambackend.domain.exception.UserAlreadyExistsException;
import com.serhii.iambackend.domain.model.User;
import com.serhii.iambackend.domain.ports.UserRepositoryPort;
import com.serhii.iambackend.infrastructure.security.PasswordConfig;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserUseCaseImpl(UserRepositoryPort userRepositoryPort, PasswordConfig passwordConfig, PasswordEncoder passwordEncoder) {
        this.userRepositoryPort = userRepositoryPort;

        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse register(RegisterUserRequest request) {

        if (userRepositoryPort.existsByEmail(request.getEmail())) {

            throw new UserAlreadyExistsException();
        }
        User user = User.builder()
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .enabled(true)
                .build();
        User savedUser = userRepositoryPort.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .email(savedUser.getEmail())
                .build();
    }

}