package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.domain.Country;

public record CreateAuthorDto(
        String name,
        String surname,
        Long countryId
) {
    public Author toAuthor(Country country) {
        return new Author(name, surname, country);
    }
}
