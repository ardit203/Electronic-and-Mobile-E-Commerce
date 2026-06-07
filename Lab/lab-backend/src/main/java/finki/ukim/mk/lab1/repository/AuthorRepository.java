package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.domain.Author;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    @EntityGraph(value = "author-entity-graph", type = EntityGraph.EntityGraphType.FETCH)
    Optional<Author> findAuthorById(Long id);
}
