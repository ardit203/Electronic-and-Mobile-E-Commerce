package finki.ukim.mk.lab1.events;

import finki.ukim.mk.lab1.model.domain.Book;

public record BookUnavailableEvent(Book book) {
}
