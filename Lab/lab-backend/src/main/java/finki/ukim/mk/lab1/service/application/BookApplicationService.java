package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.CreateBookDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDto;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.model.projection.BookExtendedProjection;
import finki.ukim.mk.lab1.model.projection.BookProjection;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface BookApplicationService {
    List<DisplayBookDto> findAll();

    Optional<DisplayBookDto> findById(Long id);

    Optional<DisplayBookDetailsDto> findWithDetailsById(Long id);

    DisplayBookDto create(CreateBookDto createBookDto);

    Optional<DisplayBookDto> update(Long id, CreateBookDto createBookDto);

    Optional<DisplayBookDto> deleteById(Long id);

    Optional<DisplayBookDto> rent(Long id);

    Page<DisplayBookDto> findAll(int page, int size, Category category, State state, Long authorId, Boolean hasAvailableCopies);

    //Projections
    List<BookProjection> findAllWithProjection();

    List<BookExtendedProjection> findAllWithExtendedProjection();

    //Views
}
