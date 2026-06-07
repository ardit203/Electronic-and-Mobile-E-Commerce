package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;
import finki.ukim.mk.lab1.repository.ActivityLogRepository;
import finki.ukim.mk.lab1.service.domain.ActivityLogService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ActivityLogServiceImpl implements ActivityLogService {
    private ActivityLogRepository activityLogRepository;

    @Override
    public List<ActivityLog> findAll() {
        return activityLogRepository.findAll();
    }

    @Override
    public Page<ActivityLog> findAll(int page, int size, LocalDateTime eventTime, EventType eventType) {
        Pageable pageable = PageRequest.of(page, size);

        return activityLogRepository.findFiltered(eventTime, eventType, pageable);
    }

    @Override
    public Optional<ActivityLog> findById(Long id) {
        return activityLogRepository.findById(id);
    }

    @Override
    public ActivityLog create(ActivityLog activityLog) {
        return activityLogRepository.save(activityLog);
    }
}
