package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.domain.Author;

public record DisplayAuthorDetailsDto(
        Long id,
        String name,
        String surname,
        DisplayCountryDto country
) {
    public static DisplayAuthorDetailsDto from(Author author) {
        return new DisplayAuthorDetailsDto(
                author.getId(),
                author.getName(),
                author.getSurname(),
                DisplayCountryDto.from(author.getCountry())
        );
    }
}
