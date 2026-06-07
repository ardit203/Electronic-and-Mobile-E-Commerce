package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.AuthLog;

import java.util.Date;
import java.util.List;

public record AuthLogDto(
        Long id,
        String username,
        String token,
        Date issuedAt,
        Date expiredAt
) {
    public static AuthLogDto from(AuthLog authLog) {
        return new AuthLogDto(
                authLog.getId(),
                authLog.getUsername(),
                authLog.getUsername(),
                authLog.getIssuedAt(),
                authLog.getExpiredAt()
        );
    }

    public static List<AuthLogDto> from(List<AuthLog> authLogs) {
        return authLogs
                .stream()
                .map(AuthLogDto::from)
                .toList();
    }
}
