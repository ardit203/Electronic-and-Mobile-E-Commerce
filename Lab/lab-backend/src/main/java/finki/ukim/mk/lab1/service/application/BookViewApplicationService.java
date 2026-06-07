package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.DisplayBookDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookViewDto;

import java.util.List;
import java.util.Optional;

public interface BookViewApplicationService {
    List<DisplayBookViewDto> findAll();

    Optional<DisplayBookViewDto> findById(Long id);
}
