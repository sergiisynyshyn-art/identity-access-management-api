package com.serhii.iambackend.application.usecase;

import com.serhii.iambackend.application.dto.LoginRequest;
import com.serhii.iambackend.application.dto.LoginResponse;
import com.serhii.iambackend.domain.model.User;
import com.serhii.iambackend.domain.ports.UserRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.serhii.iambackend.domain.exception.InvalidCredentialsException;

@Service
public class LoginUserUseCaseImpl implements LoginUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    public LoginUserUseCaseImpl(UserRepositoryPort userRepositoryPort, PasswordEncoder passwordEncoder) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepositoryPort.findByEmail(
                        request.getEmail())
                .orElseThrow(
                        InvalidCredentialsException::new);

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException();
        }

        return LoginResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .build();
    }
}
