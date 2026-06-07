package finki.ukim.mk.lab1.model.views;

import finki.ukim.mk.lab1.model.enums.Category;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Entity
@Getter
@Immutable
@Table(name = "category_stats_view")
public class CategoryStatsView {
    @Id
    @Enumerated(value = EnumType.STRING)
    private Category category;

    private Integer totalBooks;

    private Integer totalAvailableCopies;

    private Integer badConditionBooks;
}
