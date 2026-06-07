package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;

import java.time.LocalDateTime;

public record CreateActivityLogDto(
        String bookName,
        LocalDateTime eventTime,
        EventType eventType
) {
    public ActivityLog toActivityLog(){
        return new ActivityLog(bookName, eventTime, eventType);
    }
}
