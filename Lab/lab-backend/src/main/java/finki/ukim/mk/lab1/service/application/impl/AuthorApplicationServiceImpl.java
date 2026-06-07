package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.domain.Country;
import finki.ukim.mk.lab1.model.dto.CreateAuthorDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDto;
import finki.ukim.mk.lab1.model.exception.CountryNotFoundException;
import finki.ukim.mk.lab1.service.application.AuthorApplicationService;
import finki.ukim.mk.lab1.service.domain.AuthorService;
import finki.ukim.mk.lab1.service.domain.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthorApplicationServiceImpl implements AuthorApplicationService {
    private final AuthorService authorService;
    private final CountryService countryService;

    @Override
    public List<DisplayAuthorDto> findAll() {
        return DisplayAuthorDto.from(authorService.findAll());
    }

    @Override
    public Optional<DisplayAuthorDto> findById(Long id) {
        return authorService.findById(id)
                .map(DisplayAuthorDto::from);
    }

    @Override
    public Optional<DisplayAuthorDetailsDto> findWithDetailsById(Long id) {
        return authorService
                .findById(id)
                .map(DisplayAuthorDetailsDto::from);
    }

    @Override
    public DisplayAuthorDto create(CreateAuthorDto createAuthorDto) {
        Country country = countryService.findById(createAuthorDto.countryId())
                .orElseThrow(() -> new CountryNotFoundException(createAuthorDto.countryId()));

        return DisplayAuthorDto.from(authorService.create(createAuthorDto.toAuthor(country)));
    }

    @Override
    public Optional<DisplayAuthorDto> update(Long id, CreateAuthorDto createAuthorDto) {
        Country country = countryService.findById(createAuthorDto.countryId())
                .orElseThrow(() -> new CountryNotFoundException(createAuthorDto.countryId()));

        return authorService
                .update(id, createAuthorDto.toAuthor(country))
                .map(DisplayAuthorDto::from);
    }

    @Override
    public Optional<DisplayAuthorDto> deleteById(Long id) {
        return authorService
                .deleteById(id)
                .map(DisplayAuthorDto::from);
    }
}
