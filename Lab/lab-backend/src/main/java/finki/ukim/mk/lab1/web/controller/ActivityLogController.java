package finki.ukim.mk.lab1.web.controller;

import finki.ukim.mk.lab1.model.dto.DisplayActivityLogDto;
import finki.ukim.mk.lab1.model.enums.EventType;
import finki.ukim.mk.lab1.service.application.ActivityLogApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/activity-logs")
@AllArgsConstructor
public class ActivityLogController {
    private final ActivityLogApplicationService activityLogApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayActivityLogDto>> findAll() {
        return ResponseEntity.ok(activityLogApplicationService.findAll());
    }

    @GetMapping("paginated")
    public ResponseEntity<Page<DisplayActivityLogDto>> findAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) LocalDateTime eventTime,
            @RequestParam(required = false) EventType eventType

    ) {
        return ResponseEntity.ok(activityLogApplicationService.findAll(page, size, eventTime, eventType));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayActivityLogDto> findById(@PathVariable Long id) {
        return activityLogApplicationService
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
