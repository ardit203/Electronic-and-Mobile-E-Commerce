package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.model.views.BookView;

import java.util.List;

public record DisplayBookViewDto(
        Long id,
        String bookName,
        Category category,
        State state,
        Integer availableCopies,
        String authorName,
        String countryName
) {
    public static DisplayBookViewDto from(BookView bookView) {
        return new DisplayBookViewDto(
                bookView.getId(),
                bookView.getBookName(),
                bookView.getCategory(),
                bookView.getState(),
                bookView.getAvailableCopies(),
                bookView.getAuthorName(),
                bookView.getCountryName()
        );
    }

    public static List<DisplayBookViewDto> from(List<BookView> bookViews){
        return bookViews
                .stream()
                .map(DisplayBookViewDto::from)
                .toList();
    }
}
