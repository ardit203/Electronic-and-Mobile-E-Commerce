package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.domain.AuthLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthLogRepository extends JpaRepository<AuthLog, Long> {
    List<AuthLog> findByUsername(String username);
}
