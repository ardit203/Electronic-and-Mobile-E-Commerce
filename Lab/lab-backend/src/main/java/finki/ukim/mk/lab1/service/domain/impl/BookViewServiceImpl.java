package finki.ukim.mk.lab1.service.domain.impl;

import finki.ukim.mk.lab1.model.views.BookView;
import finki.ukim.mk.lab1.repository.BookViewRepository;
import finki.ukim.mk.lab1.service.domain.BookViewService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookViewServiceImpl implements BookViewService {
    private final BookViewRepository bookViewRepository;

    @Override
    public List<BookView> findAll() {
        return bookViewRepository.findAll();
    }

    @Override
    public Optional<BookView> findById(Long id) {
        return bookViewRepository.findById(id);
    }
}
