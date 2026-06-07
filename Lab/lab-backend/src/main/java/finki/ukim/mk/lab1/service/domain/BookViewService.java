package finki.ukim.mk.lab1.service.domain;

import finki.ukim.mk.lab1.model.views.BookView;

import java.util.List;
import java.util.Optional;

public interface BookViewService {
    List<BookView> findAll();
    Optional<BookView> findById(Long id);
}
