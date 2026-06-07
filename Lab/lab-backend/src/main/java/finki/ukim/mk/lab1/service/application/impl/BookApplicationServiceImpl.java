package finki.ukim.mk.lab1.service.application.impl;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.dto.CreateBookDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDetailsDto;
import finki.ukim.mk.lab1.model.dto.DisplayBookDto;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.model.exception.AuthorNotFoundException;
import finki.ukim.mk.lab1.model.projection.BookExtendedProjection;
import finki.ukim.mk.lab1.model.projection.BookProjection;
import finki.ukim.mk.lab1.repository.BookRepository;
import finki.ukim.mk.lab1.service.application.BookApplicationService;
import finki.ukim.mk.lab1.service.domain.AuthorService;
import finki.ukim.mk.lab1.service.domain.BookService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookApplicationServiceImpl implements BookApplicationService {
    private final BookService bookService;
    private final AuthorService authorService;
    private final BookRepository bookRepository;


    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(bookService.findAll());
    }

    @Override
    public Optional<DisplayBookDto> findById(Long id) {
        return bookService.findById(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDetailsDto> findWithDetailsById(Long id) {
        return bookService
                .findById(id)
                .map(DisplayBookDetailsDto::from);
    }

    @Override
    public DisplayBookDto create(CreateBookDto createBookDto) {
        Author author = authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));

        return DisplayBookDto.from(bookService.create(createBookDto.toBook(author)));
    }

    @Override
    public Optional<DisplayBookDto> update(Long id, CreateBookDto createBookDto) {
        Author author = authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));

        return bookService
                .update(id, createBookDto.toBook(author))
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> deleteById(Long id) {
        return bookService
                .deleteById(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> rent(Long id) {
        return bookService
                .rent(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public Page<DisplayBookDto> findAll(int page, int size, Category category, State state, Long authorId, Boolean hasAvailableCopies) {
        return bookService.findAll(page, size, category, state, authorId, hasAvailableCopies)
                .map(DisplayBookDto::from);
    }

    @Override
    public List<BookProjection> findAllWithProjection() {
        return bookRepository.bookProjection();
    }

    @Override
    public List<BookExtendedProjection> findAllWithExtendedProjection() {
        return bookRepository.bookExtendedProjection();
    }
}
