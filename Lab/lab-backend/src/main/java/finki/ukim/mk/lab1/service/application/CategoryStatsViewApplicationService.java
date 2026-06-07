package finki.ukim.mk.lab1.service.application;

import finki.ukim.mk.lab1.model.dto.DisplayCategoryStatsViewDto;

import java.util.List;

public interface CategoryStatsViewApplicationService {
    List<DisplayCategoryStatsViewDto> findAll();
}
