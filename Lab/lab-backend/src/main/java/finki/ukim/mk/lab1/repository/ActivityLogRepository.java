package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    @Query(value = """
            select a from ActivityLog as a
            where (:eventTime is null or a.eventTime = :eventTime)
            and (:eventType is null or a.eventType = :eventType)
            """)
    Page<ActivityLog> findFiltered(
            @Param("eventTime")
            LocalDateTime eventTime,
            @Param("eventType")
            EventType eventType, Pageable pageable
    );
}
