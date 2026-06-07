package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.model.projection.BookExtendedProjection;
import finki.ukim.mk.lab1.model.projection.BookProjection;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Book> findWithLockById(Long id);

    //Projections
    @Query(value = """
            select
            b.id as id,
            b.name as name,
            b.category as category,
            b.state as state,
            b.available_copies as availableCopies
            from books as b
            """, nativeQuery = true)
    List<BookProjection> bookProjection();

    @Query(value = """
            select
            b.id as id,
            b.name as name,
            b.category as category,
            b.state as state,
            b.available_copies as availableCopies,
            concat(a.name, ' ', a.surname) as authorName,
            c.name as countryName
            from books as b
            join authors as a on b.author_id = a.id
            join countries as c on a.country_id = c.id
            """, nativeQuery = true)
    List<BookExtendedProjection> bookExtendedProjection();


    //EntityGraph
    @EntityGraph(value = "book-entity-graph", type = EntityGraph.EntityGraphType.FETCH)
    Optional<Book> findBookById(Long bookId);

    //Pagination & filtering
    //JPQL = Java Persistence Query Language
    //it queries over entities and their fields
    //not over database tables and columns
    @Query("""
            select b from Book as b
            where
            (:category is null or b.category = :category)
            and (:state is null or b.state = :state)
            and (:authorId is null or b.author.id = :authorId)
            and (
                :hasAvailableCopies is null
                or (:hasAvailableCopies = true and b.availableCopies > 0)
                or (:hasAvailableCopies = false and b.availableCopies = 0)
                )
            """)
    Page<Book> findFiltered(
            @Param("category") Category category,
            @Param("state") State state,
            @Param("authorId") Long authorId,
            @Param("hasAvailableCopies") Boolean hasAvailableCopies,
            Pageable pageable);
}