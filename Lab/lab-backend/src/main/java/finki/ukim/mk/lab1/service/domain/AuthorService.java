package finki.ukim.mk.lab1.service.domain;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;

import java.util.List;
import java.util.Optional;

public interface AuthorService {
    List<Author> findAll();

    Optional<Author> findById(Long id);

    Author create(Author author);

    Optional<Author> update(Long id, Author author);

    Optional<Author> deleteById(Long id);
}
