package finki.ukim.mk.lab1.events;

import finki.ukim.mk.lab1.model.domain.Book;

public record BookRentedEvent(Book book) {
}