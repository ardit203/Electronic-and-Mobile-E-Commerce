package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.domain.AuthLog;
import finki.ukim.mk.lab1.model.domain.User;
import finki.ukim.mk.lab1.model.dto.*;
import finki.ukim.mk.lab1.service.application.UserApplicationService;
import finki.ukim.mk.lab1.service.domain.AuthLogService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private final UserApplicationService userApplicationService;
    private final AuthLogService authLogService;

    @GetMapping("/{username}")
    public ResponseEntity<RegisterUserResponseDto> findByUsername(@PathVariable String username) {
        return userApplicationService
                .findByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/me")
    public ResponseEntity<RegisterUserResponseDto> me(@AuthenticationPrincipal User user) {
        return userApplicationService
                .findByUsername(user.getUsername())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDto> register(@RequestBody RegisterUserRequestDto registerUserRequestDto) {
        return userApplicationService
                .register(registerUserRequestDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserResponseDto> login(@RequestBody LoginUserRequestDto loginUserRequestDto) {
        return userApplicationService
                .login(loginUserRequestDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @GetMapping("/auth-logs")
    public ResponseEntity<List<AuthLogDto>> getLogs(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(
                AuthLogDto.from(
                        authLogService.findByUsername(user.getUsername())
                )
        );
    }

//    @PutMapping("/auth-logs/{id}")
//    public ResponseEntity<?> editLog(@PathVariable Long id, @RequestBody AuthLogDto authLogDto) {
//        return ResponseEntity.ok().build();
//    }

    @DeleteMapping("/auth-logs/{id}")
    public ResponseEntity<Void> editLog(@PathVariable Long id) {
        authLogService.delete(id);
        return ResponseEntity.ok().build();
    }
}
