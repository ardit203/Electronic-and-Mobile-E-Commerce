package finki.ukim.mk.lab1.service.domain;

import finki.ukim.mk.lab1.model.views.CategoryStatsView;

import java.util.List;

public interface CategoryStatsViewService {
    List<CategoryStatsView> findAll();
}
