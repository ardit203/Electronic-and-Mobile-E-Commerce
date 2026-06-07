package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.domain.Country;
import finki.ukim.mk.lab1.repository.AuthorRepository;
import finki.ukim.mk.lab1.service.domain.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public Author create(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public Optional<Author> update(Long id, Author author) {
        return authorRepository
                .findById(id)
                .map(existing -> {
                    existing.setName(author.getName());
                    existing.setSurname(author.getSurname());
                    existing.setCountry(author.getCountry());
                    return authorRepository.save(existing);
                });
    }

    @Override
    public Optional<Author> deleteById(Long id) {
        Optional<Author> author = authorRepository.findById(id);
        author.ifPresent(authorRepository::delete);
        return author;
    }
}
