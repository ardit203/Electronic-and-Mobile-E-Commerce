package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.views.BookView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookViewRepository extends JpaRepository<BookView, Long> {
}
