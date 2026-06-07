package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.domain.AuthLog;
import finki.ukim.mk.lab1.repository.AuthLogRepository;
import finki.ukim.mk.lab1.service.domain.AuthLogService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthLogServiceImpl implements AuthLogService {
    private final AuthLogRepository authLogRepository;

    @Override
    public List<AuthLog> findByUsername(String username) {
        return authLogRepository
                .findByUsername(username);
    }

    @Override
    public AuthLog createLog(String username, String token, Date issuedAt, Date expiredAt) {
        return authLogRepository
                .save(new AuthLog(
                        username,
                        token,
                        issuedAt,
                        expiredAt
                ));
    }

    @Override
    public Optional<AuthLog> update(Long id, AuthLog authLog) {
        return authLogRepository
                .findById(id)
                .map(a -> {
                    a.setUsername(authLog.getUsername());
                    a.setToken(authLog.getToken());
                    a.setIssuedAt(authLog.getIssuedAt());
                    a.setExpiredAt(authLog.getExpiredAt());

                    return authLogRepository.save(a);
                });
    }

    @Override
    public void delete(Long id) {
        authLogRepository.deleteById(id);
    }
}
