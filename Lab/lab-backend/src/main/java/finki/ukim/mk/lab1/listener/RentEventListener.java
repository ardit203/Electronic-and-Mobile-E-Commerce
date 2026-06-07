package finki.ukim.mk.lab1.listener;

import finki.ukim.mk.lab1.events.BookCannotBeRentedEvent;
import finki.ukim.mk.lab1.events.BookRentedEvent;
import finki.ukim.mk.lab1.events.BookUnavailableEvent;
import finki.ukim.mk.lab1.model.domain.ActivityLog;
import finki.ukim.mk.lab1.model.enums.EventType;
import finki.ukim.mk.lab1.service.domain.ActivityLogService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.LocalDateTime;

@Component
@Slf4j
@AllArgsConstructor
public class RentEventListener {
    private final ActivityLogService activityLogService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void onSuccessfulBookRent(BookRentedEvent event) {
        log.info("[ASYNC - thread: {}] Book #{} - {} rented. {} copies left.",
                Thread.currentThread().getName(),
                event.book().getId(),
                event.book().getName(),
                event.book().getAvailableCopies()
        );
        activityLogService.create(new ActivityLog(
                event.book().getName(),
                LocalDateTime.now(),
                EventType.RENTED
        ));
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void onUnsuccessfulBookRent(BookCannotBeRentedEvent event) {
        log.info("[ASYNC - thread: {}] Book #{} - {} cannot be rented.",
                Thread.currentThread().getName(),
                event.book().getId(),
                event.book().getName()
        );

        activityLogService.create(new ActivityLog(
                event.book().getName(),
                LocalDateTime.now(),
                EventType.NOT_AVAILABLE
        ));
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void onBookUnavailable(BookUnavailableEvent event) {
        log.info("[ASYNC - thread: {}] Book #{} - {} is now unavailable.",
                Thread.currentThread().getName(),
                event.book().getId(),
                event.book().getName()
        );
    }
}
