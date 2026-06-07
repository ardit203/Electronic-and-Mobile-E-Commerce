package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.CreateAuthorDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayAuthorDto;

import java.util.List;
import java.util.Optional;

public interface AuthorApplicationService {
    List<DisplayAuthorDto> findAll();

    Optional<DisplayAuthorDto> findById(Long id);

    Optional<DisplayAuthorDetailsDto> findWithDetailsById(Long id);

    DisplayAuthorDto create(CreateAuthorDto createAuthorDto);

    Optional<DisplayAuthorDto> update(Long id, CreateAuthorDto createAuthorDto);

    Optional<DisplayAuthorDto> deleteById(Long id);
}
