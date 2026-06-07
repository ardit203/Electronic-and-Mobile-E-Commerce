package finki.ukim.mk.lab1.repository;

import finki.ukim.mk.lab1.model.views.CategoryStatsView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface CategoryStatsViewRepository extends JpaRepository<CategoryStatsView, Long> {
    @Modifying
    @Query(value = "call refresh_category_stats_view()", nativeQuery = true)
    void refresh();
}
