package finki.ukim.mk.lab1.model.views;

import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.Immutable;
@Entity
@Getter
@Immutable
@Table(name = "book_view")
public class BookView {
    @Id
    private Long id;

    private String bookName;

    @Enumerated(value = EnumType.STRING)
    private Category category;

    @Enumerated(value = EnumType.STRING)
    private State state;

    private Integer availableCopies;

    private String authorName;

    private String countryName;
}
