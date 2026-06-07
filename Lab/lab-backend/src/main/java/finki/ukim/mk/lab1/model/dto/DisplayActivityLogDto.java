package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;

import java.time.LocalDateTime;
import java.util.List;

public record DisplayActivityLogDto(
        Long id,
        String bookName,
        LocalDateTime eventTime,
        EventType eventType
) {
    public static DisplayActivityLogDto from(ActivityLog activityLog) {
        return new DisplayActivityLogDto(
                activityLog.getId(),
                activityLog.getBookName(),
                activityLog.getEventTime(),
                activityLog.getEventType()
        );
    }

    public static List<DisplayActivityLogDto> from(List<ActivityLog> activityLogs) {
        return activityLogs
                .stream()
                .map(DisplayActivityLogDto::from)
                .toList();
    }
}
