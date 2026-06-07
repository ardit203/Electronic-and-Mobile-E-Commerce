package finki.ukim.mk.lab1.model.domain;

import finki.ukim.mk.lab1.model.enums.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "activity_logs")
public class ActivityLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookName;

    private LocalDateTime eventTime;

    @Enumerated(value = EnumType.STRING)
    private EventType eventType;


    public ActivityLog(String bookName, LocalDateTime eventTime, EventType eventType) {
        this.bookName = bookName;
        this.eventTime = eventTime;
        this.eventType = eventType;
    }
}
