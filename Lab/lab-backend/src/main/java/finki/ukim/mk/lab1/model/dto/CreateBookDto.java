package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;

public record CreateBookDto(
        String name,
        Category category,
        Long authorId,
        State state,
        Integer availableCopies
) {
    public Book toBook(Author author) {
        return new Book(name, category, author, state, availableCopies);
    }
}
