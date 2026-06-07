package finki.ukim.mk.lab1.service.domain;

import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ActivityLogService {
    List<ActivityLog> findAll();

    Page<ActivityLog> findAll(int page, int size, LocalDateTime eventTime, EventType eventType);

    Optional<ActivityLog> findById(Long id);

    ActivityLog create(ActivityLog activityLog);

}
