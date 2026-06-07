package finki.ukim.mk.lab1.service.domain;

import finki.ukim.mk.lab1.model.domain.AuthLog;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AuthLogService {
    List<AuthLog> findByUsername(String username);
    AuthLog createLog(String username, String token, Date issuedAt, Date expiredAt);

    Optional<AuthLog> update(Long id, AuthLog authLog);
    void delete(Long id);

}

