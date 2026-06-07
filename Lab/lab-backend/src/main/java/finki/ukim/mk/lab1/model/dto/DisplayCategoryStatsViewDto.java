package finki.ukim.mk.lab1.model.dto;

import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.views.CategoryStatsView;
import java.util.List;

public record DisplayCategoryStatsViewDto(
        Category category,
        Integer totalBooks,
        Integer totalAvailableCopies,
        Integer badConditionBooks
) {
    public static DisplayCategoryStatsViewDto from(CategoryStatsView categoryStatsView) {
        return new DisplayCategoryStatsViewDto(
                categoryStatsView.getCategory(),
                categoryStatsView.getTotalBooks(),
                categoryStatsView.getTotalAvailableCopies(),
                categoryStatsView.getBadConditionBooks()
        );
    }

    public static List<DisplayCategoryStatsViewDto> from(List<CategoryStatsView> categoryStatsViews) {
        return categoryStatsViews
                .stream()
                .map(DisplayCategoryStatsViewDto::from)
                .toList();
    }
}
