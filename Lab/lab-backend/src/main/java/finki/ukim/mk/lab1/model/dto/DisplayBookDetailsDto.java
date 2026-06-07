package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;

public record DisplayBookDetailsDto(
        Long id,
        String name,
        Category category,
        State state,
        Integer availableCopies,
        DisplayAuthorDetailsDto author
) {
    public static DisplayBookDetailsDto from(Book book) {
        return new DisplayBookDetailsDto(
                book.getId(),
                book.getName(),
                book.getCategory(),
                book.getState(),
                book.getAvailableCopies(),
                DisplayAuthorDetailsDto.from(book.getAuthor())
        );
    }
}
