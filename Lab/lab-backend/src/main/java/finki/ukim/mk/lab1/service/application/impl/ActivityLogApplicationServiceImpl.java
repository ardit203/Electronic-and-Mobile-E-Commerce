package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.dto.CreateActivityLogDto;
import finki.ukim.mk.lab1.model.dto.DisplayActivityLogDto;
import finki.ukim.mk.lab1.model.enums.EventType;
import finki.ukim.mk.lab1.service.application.ActivityLogApplicationService;
import finki.ukim.mk.lab1.service.domain.ActivityLogService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ActivityLogApplicationServiceImpl implements ActivityLogApplicationService {
    private final ActivityLogService activityLogService;

    @Override
    public List<DisplayActivityLogDto> findAll() {
        return DisplayActivityLogDto.from(activityLogService.findAll());
    }

    @Override
    public Page<DisplayActivityLogDto> findAll(int page, int size, LocalDateTime eventTime, EventType eventType) {
        return activityLogService.findAll(page, size, eventTime, eventType)
                .map(DisplayActivityLogDto::from);
    }

    @Override
    public Optional<DisplayActivityLogDto> findById(Long id) {
        return activityLogService.findById(id)
                .map(DisplayActivityLogDto::from);
    }

    @Override
    public DisplayActivityLogDto create(CreateActivityLogDto createActivityLogDto) {
        return DisplayActivityLogDto.from(activityLogService.create(createActivityLogDto.toActivityLog()));
    }
}
