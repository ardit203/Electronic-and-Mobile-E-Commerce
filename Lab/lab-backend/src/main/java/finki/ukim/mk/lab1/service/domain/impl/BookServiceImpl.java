package finki.ukim.mk.lab1.service.domain.impl;


import finki.ukim.mk.lab1.events.BookCannotBeRentedEvent;
import finki.ukim.mk.lab1.events.BookRentedEvent;
import finki.ukim.mk.lab1.events.BookUnavailableEvent;
import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.repository.BookRepository;
import finki.ukim.mk.lab1.service.domain.BookService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Optional<Book> update(Long id, Book book) {
        return bookRepository
                .findById(id)
                .map(existing -> {
                    existing.setName(book.getName());
                    existing.setCategory(book.getCategory());
                    existing.setAuthor(book.getAuthor());
                    existing.setState(existing.getState());
                    existing.setAvailableCopies(book.getAvailableCopies());
                    return bookRepository.save(existing);
                });
    }

    @Override
    public Optional<Book> deleteById(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        book.ifPresent(bookRepository::delete);
        return book;
    }

    @Override
    @Transactional
//    public Optional<Book> rent(Long id) {
//        return bookRepository.findWithLockById(id)
//                .map(book -> {
//                    int newCopies = book.getAvailableCopies() - 1;
//                    if (newCopies < 0) {
//                        return book;
//                    }
//
//                    book.setAvailableCopies(newCopies);
//                    Book saved = bookRepository.save(book);
//
//                    applicationEventPublisher.publishEvent(
//                            new BookRentedEvent(saved.getId(), saved.getName(), newCopies)
//                    );
//
//
//                    if (newCopies == 0) {
//                        applicationEventPublisher.publishEvent(
//                                new BookUnavailableEvent(saved.getId(), saved.getName())
//                        );
//                    }
//
//                    return saved;
//                });
//    }

    public Optional<Book> rent(Long id) {
        return bookRepository.findWithLockById(id)
                .map(book -> {
                    int copies = book.getAvailableCopies();

                    if (copies == 0) {
                        applicationEventPublisher.publishEvent(new BookCannotBeRentedEvent(book));
                        return book;
                    }

                    book.setAvailableCopies(copies - 1);
                    Book saved = bookRepository.save(book);

                    applicationEventPublisher.publishEvent(new BookRentedEvent(saved));

                    if (copies - 1 == 0) {
                        applicationEventPublisher.publishEvent(new BookUnavailableEvent(book));
                    }
                    return saved;
                });
    }

    @Override
    public Page<Book> findAll(int page, int size, Category category, State state, Long authorId, Boolean hasAvailableCopies) {
        Pageable pageable = PageRequest
                .of(
                        page,
                        size,
                        Sort.by("name")
                                .and(Sort.by("createdAt")));

        return bookRepository.findFiltered(category,
                state,
                authorId,
                hasAvailableCopies,
                pageable);
    }
}
