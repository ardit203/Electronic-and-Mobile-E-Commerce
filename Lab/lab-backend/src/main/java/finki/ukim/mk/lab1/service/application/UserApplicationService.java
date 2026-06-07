package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.LoginUserRequestDto;
import finki.ukim.mk.lab1.model.dto.LoginUserResponseDto;
import finki.ukim.mk.lab1.model.dto.RegisterUserRequestDto;
import finki.ukim.mk.lab1.model.dto.RegisterUserResponseDto;

import java.util.Optional;

public interface UserApplicationService {
    Optional<RegisterUserResponseDto> register(RegisterUserRequestDto registerUserRequestDto);

    Optional<LoginUserResponseDto> login(LoginUserRequestDto loginUserRequestDto);

    Optional<RegisterUserResponseDto> findByUsername(String username);
}