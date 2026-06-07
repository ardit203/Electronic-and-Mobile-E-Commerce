package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.helpers.JwtHelper;
import finki.ukim.mk.lab1.model.domain.User;
import finki.ukim.mk.lab1.model.dto.LoginUserRequestDto;
import finki.ukim.mk.lab1.model.dto.LoginUserResponseDto;
import finki.ukim.mk.lab1.model.dto.RegisterUserRequestDto;
import finki.ukim.mk.lab1.model.dto.RegisterUserResponseDto;
import finki.ukim.mk.lab1.service.application.UserApplicationService;
import finki.ukim.mk.lab1.service.domain.AuthLogService;
import finki.ukim.mk.lab1.service.domain.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserApplicationServiceImpl implements UserApplicationService {
    private final UserService userService;
    private final JwtHelper jwtHelper;
    private final AuthLogService authLogService;

    @Override
    public Optional<RegisterUserResponseDto> register(RegisterUserRequestDto registerUserRequestDto) {
        User user = userService.register(registerUserRequestDto.toUser());
        RegisterUserResponseDto displayUserDto = RegisterUserResponseDto.from(user);
        return Optional.of(displayUserDto);
    }

    @Override
    public Optional<LoginUserResponseDto> login(LoginUserRequestDto loginUserRequestDto) {
        User user = userService.login(loginUserRequestDto.username(), loginUserRequestDto.password());

        String token = jwtHelper.generateToken(user);
        ///
        authLogService.createLog(
                user.getUsername(),
                token,
                jwtHelper.extractIssuedAt(token),
                jwtHelper.extractExpiration(token)
        );
        ///
        return Optional.of(new LoginUserResponseDto(token));
    }

    @Override
    public Optional<RegisterUserResponseDto> findByUsername(String username) {
        return userService
                .findByUsername(username)
                .map(RegisterUserResponseDto::from);
    }
}

