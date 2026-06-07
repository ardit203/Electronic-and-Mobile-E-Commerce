package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.CreateActivityLogDto;
import finki.ukim.mk.lab1.model.dto.DisplayActivityLogDto;
import finki.ukim.mk.lab1.model.enums.EventType;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ActivityLogApplicationService {
    List<DisplayActivityLogDto> findAll();

    Page<DisplayActivityLogDto> findAll(int page, int size, LocalDateTime eventTime, EventType eventType);

    Optional<DisplayActivityLogDto> findById(Long id);

    DisplayActivityLogDto create(CreateActivityLogDto createActivityLogDto);
}
